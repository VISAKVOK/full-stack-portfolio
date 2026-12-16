import professionalPhoto from "../../../../public/images/professonal.jpg"
import Image from "next/image"

export default function CardProfile() {
  return (
    <div>
        <Image src={professionalPhoto} alt="My Profile" className="rounded-2xl" />


    </div>
  )
}
