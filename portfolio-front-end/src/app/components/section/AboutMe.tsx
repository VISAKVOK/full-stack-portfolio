import AboutMeCard from "../cards/AboutMeCard";

export default function AboutMe() {
  return (
    <div className=" scroll-mt-16 py-24 page-container1">
        
        <h2 className="text-3xl mb-16 text-center">AboutMe</h2>

        <section className="grid lg:grid-cols-12 grid-cols-1 gap-10 items-center" >

            <section className="col-span-5 ">
                <AboutMeCard/>
            </section>

            <section className="col-span-7 flex flex-col gap-6">

               
                <p className=" text-font-banner mt-5 text-xl">
                    Hi, my name is Visak. I am currently studying Information Technology Engineering at the Royal University of Phnom Penh. 
                    I have been interested in programming since my freshman year. What sparked my interest was the opportunity to put my knowledge
                    into practice. Over time, programming became a habit. I aspire to become a developer who builds scalable and maintainable software and creates innovative solutions that benefit
                </p>

                 <p className=" text-font-banner mt-5 text-xl ">
                   Throughout my academic journey, I developed FoodFlow and ChatMe, improving my time management, debugging, and problem-solving skills.
                    FoodFlow was particularly challenging because, as a junior developer, I struggled to manage its growing complexity and keep track of the business logic.
                </p>
                 <p className=" text-font-banner mt-5 text-xl ">
                   I enjoy teamwork and approach difficult problems by identifying their root causes. I continuously improve my technical skills through AI-assisted learning and YouTube tutorials.
                    My goal is to become a skilled developer who solves problems efficiently and creates innovative solutions. In the future, I plan to expand my knowledge of microservices, DevOps, machine learning, deep learning, and Power BI.
                </p>

                <section className="col-span-4">

                </section>
            </section>
        </section>

    </div>
  )
}
