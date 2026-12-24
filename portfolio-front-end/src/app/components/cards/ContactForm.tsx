"use client"

import { Button } from "@/components/ui/button"
import {
  Field,
  FieldDescription,
  FieldGroup,
  FieldLabel,
} from "@/components/ui/field"
import { Input } from "@/components/ui/input"

import { Textarea } from "@/components/ui/textarea"
import { error } from "console";
import { useState, type SubmitEvent } from "react";
import { json } from "stream/consumers";

interface ContactForm {

    fullName: string;
    emailAddress: string;
    message: string;

}


export function InputForm() {

  const countries = [
    { label: "United States", value: "us" },
    { label: "United Kingdom", value: "uk" },
    { label: "Canada", value: "ca" },
  ]

    const [loading, setLoading] = useState(false);
    
    async function handleSubmit(e: SubmitEvent<HTMLFormElement>) {
      
      e.preventDefault();

      const form = e.currentTarget;
      
      const formData = new FormData(form);

      const data: ContactForm = {

          fullName: String(formData.get("fullName")),
          emailAddress: String(formData.get("emailAddress")),
          message: String(formData.get("message")),

      }

      try {

        setLoading(true);

        const response = await fetch(
              "http://localhost:8080/api/v1/form",

              {
                  method: "POST",
                  headers: {
                      "Content-Type" : "Application/json",

                  },

                  body: JSON.stringify(data),

              }
        );

        if(!response.ok){

          throw new Error("Failed to Send messages!");
        }

        alert("Message send succes.");

        form.reset();

      } catch(error){

        console.error(error);
        alert("Fail to send message!");

      } finally {

          setLoading(false);
      }

    }


  return (
    <form onSubmit={handleSubmit} className="w-full max-w-xl border-2 p-10 rounded-xl ">
      <FieldGroup>
        <Field>
          <FieldLabel htmlFor="form-name">Full Name</FieldLabel>
          <Input id="form-name" name="fullName" type="text"  className="py-5" placeholder="Your Name" required />
        </Field>

        <Field>
          <FieldLabel htmlFor="form-email">Email</FieldLabel>
          <Input id="form-email" name="emailAddress" type="email" className="py-5" placeholder="YourEmail@example.com" required/>
        
        </Field>

        <Field >
          <FieldLabel  htmlFor="form-address">Message</FieldLabel>
          <Textarea id="form-address" name="message" required className="h-40 resize-none " placeholder="Hi visak! I review you project" />

        </Field>
        <Field orientation="horizontal">  
            <Button className="bg-button" type="submit" disabled={loading}> {loading ? "sending.. " : "Send message"} </Button>
        </Field>
      </FieldGroup>
    </form>
  )
}
