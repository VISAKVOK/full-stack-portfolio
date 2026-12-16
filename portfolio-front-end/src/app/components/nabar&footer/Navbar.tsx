"use client"

import { useState } from "react";
import Button from "../button/Button";
import { Download } from 'lucide-react';

export default function Navbar() {

    const [active, setActive] = useState("home");

    const navItems = [
        "Home",
        "About",
        "Skills",
        "Projects",
        "Journey",
        "Educations",
        "Contacts",
    ]

  return (
    <div className="h-20 place-items-center flex place-content-between mx-20">
        

        <section>
            
            <h2 className="text-xl font-semibold text-button" >Visak.stuido</h2>
        </section>


        <section className="flex gap-6 border border-gray-300 px-4 px-auto py-2 rounded-2xl ">
            {navItems.map((item) => (
                <a  key={item} 
                    href={`#${item.toLowerCase}`}
                    onClick={() => setActive(item.toLowerCase())}
                     className={`transition-colors duration-200 hover:text-button ${
                        active === item.toLowerCase()
                        ? "text-button font-bold text-lg"
                        : "text-gray-600 text-lg font-semibold"
            }`}
                    >{item}</a>
            ))}


         </section>

        <section>
            <Button icon= <Download className="size-5"/> text="Download CV" textColor="text-white" color="bg-button" width="20"/> 
            
        </section>

    </div>
  )
}
