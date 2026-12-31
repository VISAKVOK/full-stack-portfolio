"use client"

import { IconType } from "react-icons";
import SkillButton from "../button/SkillButton";
import { FaDocker, FaJava, FaGitAlt, FaGithub, FaHtml5, FaCss3Alt, FaReact,} from "react-icons/fa";
import { SiFlutter, SiSpringboot, SiDart, SiTailwindcss, SiNextdotjs, SiSpring, SiSpringsecurity, SiPostgresql, SiPhp, SiLaravel, SiTypescript, SiJavascript, } from "react-icons/si";
import { useEffect, useState } from "react";


type Skill = {
  id: number;
  name: string;
  icon: string;

}

export const skillIcons: Record<string, {icon: IconType; color: string}> = {

  java: {icon: FaJava,color: "#E76F00",},
  docker: {icon: FaDocker,color: "#2496ED", },
  springboot: {icon: SiSpringboot,color: "#6DB33F",},
  flutter: { icon: SiFlutter, color: "#02569B",},
  git: { icon: FaGitAlt, color: "#F05032" },
  github: { icon: FaGithub, color: "#181717" },
  dart: { icon: SiDart, color: "#0175C2" },
  html: { icon: FaHtml5, color: "#E34F26" },
  css: { icon: FaCss3Alt, color: "#1572B6" },
  tailwind: { icon: SiTailwindcss, color: "#06B6D4" },
  nextjs: { icon: SiNextdotjs, color: "#000000" },
  react: { icon: FaReact, color: "#61DAFB" },
  spring: { icon: SiSpring, color: "#6DB33F" },
  springsecurity: { icon: SiSpringsecurity, color: "#6DB33F" },
  postgresql: { icon: SiPostgresql, color: "#4169E1" },

  php: { icon: SiPhp, color: "#777BB4" },
  laravel: { icon: SiLaravel, color: "#FF2D20" },
  typescript: { icon: SiTypescript, color: "#3178C6" },
  javascript: { icon: SiJavascript, color: "#F7DF1E" },
};

export default function TechnicalSkills() {

  const [skills, setSkill] = useState<Skill[]>([]);

  useEffect(() => {

    async function getSkills() {
        try {
          // const response = await fetch("http://localhost:8080/api/v1/skill");
          const response = await fetch(`${process.env.NEXT_PUBLIC_API_URL}/skill`);
    
          if(!response.ok){
              throw new Error("Failed to fetch skill end point!");
          }
    
          const data = await response.json();
    
          setSkill(data);
    
        } 
        catch(error) {
          console.error(error);
          
        }
    
      }
      getSkills();
    
      }, []);


  return (
    <div className=" scroll-mt-16 py-20  page-container">

        <h2 className="text-3xl mb-10 text-center">Technical Skills</h2>

        <section className="flex flex-wrap gap-4 justify-center mx-40">

          {skills.map((skill) => {
              const item = skillIcons[skill.icon];
              const Icon = item?.icon;

              return (
                <section key={skill.id}>
                    {/* <SkillButton  key={skill.id} name={skill.name} icon={Icon && <Icon size={24} color={item.color}/>}/> */}
                    <SkillButton name={skill.name} icon={Icon && <Icon size={24} color={item.color}/>}/>
                </section>
              )
          })}

        </section>
    </div>
  )
}
