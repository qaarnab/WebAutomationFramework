package com.arnab.utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class generatePrompt {

    public static void main(String[] args) throws IOException {

        String[] actions = {
                "Explain","Describe","Summarize","List","Compare","Analyze",
                "Generate ideas for","Outline","Discuss","Evaluate",
                "Provide examples of","Write about","Create a guide for",
                "Give tips for","Identify challenges in","Predict the future of",
                "Debate the pros and cons of","Break down","Teach a beginner about","Write a short overview of"
        };

        String[] topics = {
                "artificial intelligence","machine learning","software testing",
                "Java programming","web development","cybersecurity",
                "cloud computing","data science","blockchain",
                "mobile app development","game development","DevOps",
                "API design","database optimization","microservices",
                "distributed systems","automation","test automation",
                "UI testing","performance testing"
        };

        String[] contexts = {
                "for beginners","for experienced developers","in a startup environment",
                "in enterprise systems","in real-world projects","for interview preparation",
                "in a production system","for a tutorial","for a technical blog",
                "for a coding bootcamp","with practical examples","step by step",
                "with best practices","with common mistakes","with real case studies",
                "in modern software teams","for students","for engineers",
                "in simple terms","in depth"
        };

        int target = 10000;
        int count = 0;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("prompt.csv"))) {

            outer:
            for (String action : actions) {
                for (String topic : topics) {
                    for (String context : contexts) {

                        writer.write(action + " " + topic + " " + context + ".");
                        writer.newLine();

                        count++;

                        if (count >= target)
                            break outer;
                    }
                }
            }
        }

        System.out.println("Generated prompt.csv with " + count + " prompts");
    }
}