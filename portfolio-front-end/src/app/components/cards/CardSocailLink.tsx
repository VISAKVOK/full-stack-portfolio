import { ReactNode } from "react";

interface LinkCard {
  name: string;
  url: string;
  icon: ReactNode;
}

export default function CardSocailLink({ name, url, icon }: LinkCard) {
  return (
    <a
      href={url}
      target="_blank"
      rel="noopener noreferrer"
      className="h-auto mt-5 w-auto gap-1
                 transition-all duration-300 hover:-translate-y-1
                 hover:shadow-md hover:border-purple-400">
      
        <div className="rounded-lg bg-gray-100 text-xl p-5 flex gap-5">
          <h2>{icon} </h2>
          <h2 className="font-mono text-sm uppercase tracking-wider text-gray-500"> {name} </h2>
        </div>
      
    </a>
  );
}