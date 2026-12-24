import AboutMe from "./components/section/AboutMe";
import Hero from "./components/section/Hero";
import TechnicalSkills from "./components/section/TechnicalSkills";

export default function Home() {
  return (
    <div className="flex flex-col flex-1 items-center justify-center font-sans ">

      
        <Hero/>
        <AboutMe/>
        <TechnicalSkills/>
    </div>
  );
}
