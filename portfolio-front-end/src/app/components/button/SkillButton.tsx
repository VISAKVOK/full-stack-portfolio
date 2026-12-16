import { ReactNode } from "react"


type skillButton = {
    icon: ReactNode;
    name: string;
}


export default function SkillButton({icon, name}: skillButton) {
  return (
    <div className="border border-font-banner hover:scale-105 flex items-center px-5 px-auto py-3 rounded-lg gap-1 ">
        {icon}
        <h3 className="font-medium">{name}</h3>
    </div>
  )
}
