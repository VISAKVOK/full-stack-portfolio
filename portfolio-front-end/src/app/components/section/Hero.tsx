import Button from "../button/Button";
import { Send } from 'lucide-react';
import CardProfile from "../cards/CardProfile";

export default function Hero() {
  return (
    <section className=' h-auto scroll-mt-16 grid grid-cols-12 place-items-center bg-bg rounded-2xl my-5 py-15 px-10 px-auto gap-5 '>

        <section className="col-span-7">
            <h3 className="text-2xl font-medium text-font-banner">Vok Visak</h3>
            <h3 className="text-2xl font-medium text-font-banner">Junior Full-stack Developer</h3>
            <h2 className="text-5xl my-8 font-medium text-font-banner">Building Digital Experiences Through Code </h2>
            <p className="text-lg mb-3 font-medium text-font-banner">Passionate developer focused on engineering modern web applications, designing resilient RESTful APIs, and crafting clean, maintainable digital experiences from end to end. </p>
            
            <section className="flex gap-3 ">
                <a href="#projects">
                    <Button color="bg-button" text="Explore my work " textColor="text-white" width="w-auto " />

                </a>

                <a href="#contact">
                    <Button color="bg-none" text="Contact me " textColor="text-font-banner" width="w-auto" icon= <Send className="size-5"/> />

                </a>

            </section>
        </section>

        <section className=" col-span-5 ">   
            <CardProfile/>
        </section>
    </section>
  )
}
