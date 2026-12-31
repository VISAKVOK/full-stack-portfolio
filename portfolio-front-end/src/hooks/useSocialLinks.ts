"use client";

import { useEffect, useState } from "react";

interface SocialLink {
  socialName: string;
  url: string;
  iconName: string;
}

export function useSocialLinks() {
  const [socialLinks, setSocialLinks] = useState<SocialLink[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    async function getSocialLinks() {
      try {
        const response = await fetch(
          // "http://localhost:8080/api/v1/social-links"
          `${process.env.NEXT_PUBLIC_API_URL}/social-links`
        );

        if (!response.ok) {
          throw new Error("Failed to fetch social links");
        }

        const data = await response.json();
        console.log("API Response:", data);
console.table(data);

        setSocialLinks(data);
      } catch (error) {
        console.error(error);
        setError("Failed to load social links");
      } finally {
        setLoading(false);
      }
    }

    getSocialLinks();
  }, []);

  return { socialLinks, loading, error };
}