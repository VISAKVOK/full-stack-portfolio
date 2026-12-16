import { ReactNode } from "react"

type Button = {
    icon?: ReactNode;
    text: string;
    color: string;
    width: string;
    textColor: string;

}


export default function Button({icon, text, color, width, textColor}: Button) {
  return (
    <button style={{ backgroundColor: color }} className={`border px-auto px-4 flex justify-center py-2.5 gap-2 rounded-lg ${textColor} ${color} ${width}`}>
        {icon}
        {text}

    </button>
  )
}
