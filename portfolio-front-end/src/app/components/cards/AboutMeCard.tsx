import Image from "next/image"
import professionalPhoto from "../../../../public/images/professonal.jpg"
import Button from "../button/Button";

type cardInfor = {
    roleFocus: string;
    perferredStack: string;
    education: string;
    workModel: string;

}

export default function AboutMeCard() {
  return (
    <div className="rounded-xl border w-fit p-5 mx-auto shadow-sm">
        
        <section className="place-items-center pb-2">

            <Image className="rounded-xl w-full max-w-sm h-fit object-cover" src={professionalPhoto} alt="professional Photo"/>

        </section>

        <section className="pt-2 px-1 w-auto flex flex-col gap-2">
            <h3 className="text-xl text-font-banner " >Role Focus: </h3>
            <h3 className="text-xl text-font-banner ">Preferred Stack:</h3>
            <h3 className="text-xl text-font-banner ">Education:</h3>
            <h3 className="text-xl text-font-banner ">Work Model:</h3>
            <Button width="w-full py-3 text-center " color="bg-button" text="Get In Touch" textColor="text-white"/>
        </section>   

        

    </div>
  )
}
