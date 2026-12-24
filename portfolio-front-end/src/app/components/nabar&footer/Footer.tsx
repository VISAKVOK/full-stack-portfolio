"use client";

import { useSocialLinks } from "@/hooks/useSocialLinks";
import type { ReactNode } from "react";

import { siteConfig } from "@/config/site";
import { cn } from "@/lib/utils";

import {
  Footer,
  FooterBottom,
  FooterColumn,
  FooterContent,
} from "@/components/ui/footer";

import { ModeToggle } from "@/components/ui/mode-toggle";

interface FooterLink {
  text: string;
  href: string;
}

interface FooterColumnProps {
  title: string;
  links: FooterLink[];
}

interface FooterProps {
  logo?: ReactNode;
  name?: string;
  columns?: FooterColumnProps[];
  copyright?: string;
  policies?: FooterLink[];
  showModeToggle?: boolean;
  className?: string;
}

export default function FooterSection({
  logo,
  name = siteConfig.name,
  columns,
  copyright = siteConfig.footer.copyright,
  policies = [],
  showModeToggle = true,
  className,
}: FooterProps) {

  // Fetch social links from backend
  const { socialLinks, loading, error } = useSocialLinks();

  // Configure footer columns
  const footerColumns: FooterColumnProps[] =  [
    // Footer navigation
    {
      title: "Navigation",
      links: siteConfig.footer.navigation
        .slice(0, 3)
        .map((item) => ({
          text: item.name,
          href: item.href,
        })),
    },

    // Portfolio sections
    {
      title: "Explore",
      links: siteConfig.footer.navigation
        .slice(3)
        .map((item) => ({
          text: item.name,
          href: item.href,
        })),
    },

    // Social media from API
    {
      title: "Connect",
      links: socialLinks.map((item) => ({
        text: item.socialName,
        href: item.url,
      })),
    },
  ];

  return (
    <footer
      className={cn(
        "bg-background w-full px-4 scroll-mt-16",
        className
      )}
    >
      <div className="max-w-container mx-auto">
        <Footer>
          <FooterContent className="flex justify-center gap-30">

            {/* Personal information */}
            <FooterColumn className="col-span-2 sm:col-span-3 md:col-span-1 mx-20">
              <div className="flex items-center gap-2">
                {logo}

                <h3 className="text-xl font-bold">
                  {name}
                </h3>
              </div>

              <p className="text-muted-foreground text-sm">
                {siteConfig.description}
              </p>
            </FooterColumn>

            {/* Footer columns */}
            {footerColumns.map((column) => (
              <FooterColumn key={column.title}>

                <h3 className="text-md pt-1 font-semibold">
                  {column.title}
                </h3>

                {/* Loading social links */}
                {!columns && column.title === "Connect" && loading && (
                  <p className="text-muted-foreground text-sm">
                    Loading...
                  </p>
                )}

                {/* Error fetching social links */}
                {!columns && column.title === "Connect" && error && (
                  <p className="text-red-500 text-sm">
                    {error}
                  </p>
                )}

                {/* Display links */}
                {column.links.map((link) => (
                  <a
                    key={`${link.href}-${link.text}`}
                    href={link.href}
                    target={link.href.startsWith("http") ? "_blank" : undefined}
                    rel="noopener noreferrer"
                    className="text-muted-foreground text-sm hover:text-foreground transition-colors"
                  >
                    {link.text}
                  </a>
                ))}

              </FooterColumn>
            ))}

          </FooterContent>

          {/* Copyright and theme toggle */}
          <FooterBottom>
            <div>{copyright}</div>

            <div className="flex items-center gap-4">

              {policies.map((policy) => (
                <a
                  key={`${policy.href}-${policy.text}`}
                  href={policy.href}
                >
                  {policy.text}
                </a>  
              ))}

              {showModeToggle && <ModeToggle />}

            </div>
          </FooterBottom>
        </Footer>
      </div>
    </footer>
  );
}