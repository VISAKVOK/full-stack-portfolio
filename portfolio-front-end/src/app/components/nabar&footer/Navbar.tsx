"use client"

import Button from "../button/Button";
import { Download } from "lucide-react";
import Link from "next/link";
import { useEffect, useState } from "react";

const navLinks = [
  { name: "Home", href: "#home" },
  { name: "About", href: "#about" },
  { name: "Skills", href: "#skills" },
  { name: "Projects", href: "#projects" },
  { name: "Journey", href: "#journey" },
  { name: "Education", href: "#education" },
  { name: "Contact", href: "#contact" },
];

export default function Navbar() {

  const [active, setActive] = useState("#home");

    useEffect(() => {
        const handleScroll = () => {

            let current = "#home";

            navLinks.forEach((item) => {
                const section = document.getElementById(
                    item.href.substring(1)
                );

                if (section) {
                    const sectionTop =
                        section.getBoundingClientRect().top;

                    if (sectionTop <= 150) {
                        current = item.href;
                    }
                }
            });

            if (
                window.innerHeight + window.scrollY >=
                document.documentElement.scrollHeight - 2
            ) {
                current = "#contact";
            }

            setActive(current);
        };

        handleScroll();

        window.addEventListener("scroll", handleScroll);

        return () => {
            window.removeEventListener("scroll", handleScroll);
        };

    }, []);

  return (
    <header className="sticky top-0 z-50 w-full bg-white/80 backdrop-blur-md">

      <div className="h-20 flex items-center justify-between mx-20">

        {/* Logo */}
        <section>
          <h2 className="text-xl font-semibold text-button">
            Visak.stuido
          </h2>
        </section>

        {/* Navigation */}
        <section className="flex gap-6 border border-gray-300 px-4 py-2 rounded-2xl">

          {navLinks.map((item) => (
            <Link
              key={item.href}
              href={item.href}
              onClick={() => setActive(item.href)}
              className={`text-lg transition-colors duration-200 hover:text-button ${
                active === item.href
                  ? "text-button font-bold"
                  : "text-gray-600 font-semibold"
              }`}
            >
              {item.name}
            </Link>
          ))}

        </section>

        {/* Download CV */}
        <section>
          <Button
            icon={<Download className="size-5" />}
            text="Download CV"
            textColor="text-white"
            color="bg-button"
            width="20"
          />
        </section>

      </div>

    </header>
  );
}