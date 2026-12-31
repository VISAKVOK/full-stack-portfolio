"use client"

import CardSocailLink from "../cards/CardSocailLink";
import { InputForm } from "../cards/ContactForm";
import {FaGithub} from "react-icons/fa";
import { IconType } from "react-icons";
import { ImTelegram } from "react-icons/im";
import { TbMessageHeart } from "react-icons/tb";
import { BsLinkedin } from "react-icons/bs";
import { useEffect, useState } from "react";


export const skillIcons: Record<string, { icon: IconType; color: string }> = {
  github: { icon: FaGithub, color: "#181717" },
  linkedin: { icon: BsLinkedin, color: "#0A66C2" },
  gmail: { icon: TbMessageHeart, color: "#EA4335" },
  telegram: { icon: ImTelegram, color: "#26A5E4" },
  
};

interface LinkCard {
  socialId: number;
  socialName: string;
  url: string;
  iconName: string;
}

export default function WorkTogether() {

    const [socialLinks, setSocialLink] = useState<LinkCard[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(""); 

    useEffect(() => {

        async function getSocialLink() {
            try {
                // const response = await fetch("http://localhost:8080/api/v1/social-links");
                const response = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/social-links`);
                    
                if(!response.ok){
                    throw new Error("Failed to fetch Link Cards!");
                }

                const data = await response.json();
                setSocialLink(data);
            
            } 
            catch (error) {
                    
                console.error(error);
                setError("Load to fetchnig Link Cards!");

            } 
            finally {
                setLoading(false);
            }
        }

        getSocialLink();

    }, []); 

        if (error) {
            return (
            <p className="text-red-500 text-2xl font-bold text-center">
                {error}
            </p>
            );
        }


        if (loading) {
            return (
            <p className="text-font-banner text-2xl font-bold text-center">
                Loading Education...
            </p>
            );
        }

  return (
    
     <div className=" scroll-mt-16 py-16 page-container">
        
        <h2 className="text-3xl mb-16 text-center">
            Let&apos;s Work Together
        </h2>
        
        <section className="grid grid-cols-12 ">
            <section className="col-span-5">
                <h3>Have a project in mind or looking for a dedicated developer?</h3>
                <p>
                    I am actively interviewing and open to discussing full-time software engineering roles, junior backend/full-stack positions, 
                    and collaborative tech ventures. Feel free to reach out directly through any preferred channel.

                </p>
                
                <div className="grid grid-cols-2 gap-4 mt-8">
                {socialLinks.map((link) => {
                    const iconData = skillIcons[link.iconName.toLowerCase()];
                    const Icon = iconData?.icon;

                    return (
                        <CardSocailLink
                            key={link.socialId}
                            name={link.socialName}
                            url={link.url}
                            icon={
                                Icon && <Icon size={24} color={iconData.color} />
                            }
                        />
                    );
                })}
            </div>
            </section>

            <section className="col-span-7 flex justify-end">
                <InputForm/>
            </section>
        </section>

    </div>

  )
}
