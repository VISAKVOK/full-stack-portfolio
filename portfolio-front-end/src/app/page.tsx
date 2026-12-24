import AboutMe from "./components/section/AboutMe";
import DevelopmentJourney from "./components/section/DevelopmentJourney";
import Education from "./components/section/Education";
import FeatureProject from "./components/section/FeatureProject";
import Hero from "./components/section/Hero";
import TechnicalSkills from "./components/section/TechnicalSkills";
import WorkTogether from "./components/section/WorkTogether";


export default function Home() {
  return (
    <div className="flex flex-col flex-1 items-center justify-center font-sans">

      <section id="home" className="w-full scroll-mt-16">
        <Hero />
      </section>

      <section id="about" className="w-full scroll-mt-16">
        <AboutMe />
      </section>

      <section id="skills" className="w-full scroll-mt-16">
        <TechnicalSkills />
      </section>

      <section id="projects" className="w-full scroll-mt-16">
        <FeatureProject />
      </section>

      <section id="journey" className="w-full scroll-mt-16">
        <DevelopmentJourney />
      </section>

      <section id="education" className="w-full scroll-mt-16">
        <Education />
      </section>

      <section id="contact" className="w-full scroll-mt-16">
        <WorkTogether />
      </section>

    </div>
  );
}