"use client";

import { useEffect, useState, useRef } from "react";
import {
  Card,
  CardHeader,
  CardTitle,
  CardDescription,
} from "@/components/ui/card";

interface Journey {
  id: number;
  name: string;
  description: string;
  date: string;
}

export default function DevelopmentJourney() {
  const [journeys, setJourneys] = useState<Journey[]>([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const timelineRef = useRef<HTMLDivElement>(null);
  const progressRef = useRef<HTMLDivElement>(null);

  // Fetch journey cards from backend
  useEffect(() => {
    async function getJourneyCard() {
      try {
        const response = await fetch(
          // "http://localhost:8080/api/v1/journey-card"
          `${process.env.NEXT_PUBLIC_API_URL}/journey-card`
        );

        if (!response.ok) {
          throw new Error("Failed to fetch journey cards!");
        }

        const data = await response.json();

        if (!Array.isArray(data?.content)) {
          throw new Error("Invalid journey response format!");
        }

        setJourneys(data.content);

      } catch (error) {
        console.error(error);
        setError("Could not load journey cards!");
      } finally {
        setLoading(false);
      }
    }

    getJourneyCard();
  }, []);

  // Move colored dot and rotate circles when scrolling
  useEffect(() => {
    const timeline = timelineRef.current;
    const dot = progressRef.current;

    if (!timeline || !dot) return;

    const circles =
      timeline.querySelectorAll<HTMLElement>("[data-circle]");

    const borders =
      timeline.querySelectorAll<HTMLElement>("[data-border]");

    if (circles.length === 0) return;

    const handleScroll = () => {
      const rect = timeline.getBoundingClientRect();

      const first = circles[0].getBoundingClientRect();

      const last =
        circles[circles.length - 1].getBoundingClientRect();

      // First circle position
      const start =
        first.top - rect.top + first.height / 2;

      // Last circle position
      const end =
        last.top - rect.top + last.height / 2;

      // Center of the screen
      const position =
        window.innerHeight / 2 - rect.top;

      // Prevent dot from moving beyond the timeline
      const progress = Math.min(
        Math.max(position, start),
        end
      );

      // Move the colored dot
      dot.style.top = `${progress}px`;

      // Rotate all dashed borders
      borders.forEach((border) => {
        border.style.transform =
          `rotate(${window.scrollY * 0.3}deg)`;
      });
    };

    handleScroll();

    window.addEventListener("scroll", handleScroll, {
      passive: true,
    });

    window.addEventListener("resize", handleScroll);

    const observer = new ResizeObserver(handleScroll);

    observer.observe(timeline);

    return () => {
      window.removeEventListener("scroll", handleScroll);
      window.removeEventListener("resize", handleScroll);
      observer.disconnect();
    };
  }, [journeys, loading]);

  // Error state
  if (error) {
    return (
      <p className="text-red-500 text-2xl font-bold text-center">
        {error}
      </p>
    );
  }

  // Loading state
  if (loading) {
    return (
      <p className="text-font-banner text-2xl font-bold text-center">
        Loading Journey Cards...
      </p>
    );
  }

  // Empty state
  if (journeys.length === 0) {
    return (
      <p className="text-center">
        No journey cards found.
      </p>
    );
  }

  return (
    <section id="journey" className="py-20 scroll-mt-16">

      <h2 className="text-3xl mb-16 text-center">  My Development Journey </h2>

      <div ref={timelineRef} className="relative flex flex-col gap-12" >

        {/* Middle line */}
        <div className="absolute left-4 md:left-1/2 top-0 h-full w-0.5 -translate-x-1/2 bg-button/30"  />

        {/* Single moving colored dot */}
        <div ref={progressRef} className="absolute left-4 md:left-1/2
            -translate-x-1/2 -translate-y-1/2
            size-3 rounded-full bg-button
            z-20 pointer-events-none
            shadow-[0_0_12px_var(--button)]" />

        {/* Journey cards */}
        {journeys.map((journey, index) => {
          const isLeft = index % 2 === 0;

          return (
            <div key={journey.id} className="relative grid
                        grid-cols-1 md:grid-cols-2
                        items-center
                        gap-3 md:gap-20
                        pl-12 md:pl-0"
            >

              {/* Card */}
              <Card className={`w-full md:max-w-sm
                  transition-all duration-300
                  hover:-translate-y-1
                  hover:border-button
                  hover:shadow-lg
                  ${
                    isLeft
                      ? "order-2 md:order-1 md:text-right md:justify-self-end w-xs"
                      : "order-2 text-left md:justify-self-start"
                  }`}
              >
                <CardHeader>

                  {/* Stage number */}
                  <span className="text-xs font-mono
                    tracking-widest text-button">
                    STAGE {String(index + 1).padStart(2, "0")}
                  </span>

                  {/* Journey name */}
                  <CardTitle className="text-xl">
                    {journey.name}
                  </CardTitle>

                  {/* Journey description */}
                  <CardDescription>
                    {journey.description}
                  </CardDescription>

                </CardHeader>
              </Card>

              {/* Rotating circle */}
              <JourneyCircle />

              {/* Date */}
              <p className={`text-xl md:text-2xl font-semibold text-button
                  ${
                    isLeft
                      ? "order-1 md:order-2 text-left"
                      : "order-1 md:text-right"
                  }`}
              >
                {journey.date}
              </p>

            </div>
          );
        })}

      </div>
    </section>
  );
}

// Reusable timeline circle
function JourneyCircle() {
  return (
    <div data-circle className="absolute left-4 md:left-1/2 top-1/2
        -translate-x-1/2 -translate-y-1/2
        flex size-8 items-center justify-center
        rounded-full bg-background z-10" >

      {/* Rotating dashed border */}
      <div data-border className="absolute inset-0 rounded-full border-2  border-dashed border-button" />

    </div>
  );
}