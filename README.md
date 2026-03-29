# AR LLM AI Application
A Spring Boot application that integrates multiple AI providers for 
various language model tasks. This application provides a unified interface to interact with different AI models including OpenAI, Google Gemini, Anthropic Claude, Mistral AI, and local Ollama models.

# RAG (Retrieval-Augmented Generation) - Complete Guide

# This project uses Spring AI
- to integrate multiple AI model providers into a Spring Boot application. Below are the dependencies and their purposes:

- spring-ai-core
Core framework for Spring AI. Provides base APIs and abstractions to integrate different AI providers.

- spring-ai-vertex-ai-gemini-spring-boot-starter
Integrates Google Vertex AI Gemini models into Spring Boot applications.

- spring-ai-mistral-ai-spring-boot-starter
Adds support for Mistral large language models using Spring AI.

- spring-ai-anthropic-spring-boot-starter
Allows access to Anthropic’s Claude language models via Spring AI.

- spring-ai-openai-spring-boot-starter
Enables use of OpenAI models like GPT through Spring AI.

- spring-ai-ollama-spring-boot-starter
Integrates Ollama LLM models into Spring Boot applications.

1. OpenAI GPT Models
   Configuration Key: openai
   Provider: OpenAI
   Base URL: https://api.openai.com/v1

Available Models:
Model	Context Window	Training Data	Parameters	Best For
gpt-4o	128K tokens	Up to Oct 2023	Unknown	Multimodal tasks, reasoning
gpt-4o-mini	128K tokens	Up to Oct 2023	Unknown	Cost-effective applications
gpt-4	8K tokens	Up to Apr 2023	~1.7T	Complex problem solving
gpt-3.5-turbo	16K tokens	Up to Sep 2021	175B	High-volume, fast responses
Technical Specifications:
Input Format: Text, Images (multimodal)

Output Format: Text

Rate Limits: Varies by model and tier

Supported Languages: 50+ languages

Max Output: 4,096 tokens

Use Cases:
General Chat & Conversations: Natural dialogue processing

Code Generation & Debugging: Multiple programming languages

Content Creation: Articles, blogs, creative writing

Data Analysis: Interpretation and insights generation

Multimodal Tasks: Image analysis and description

2. Google Vertex AI Gemini
   Configuration Key: vertex.ai.gemini
   Provider: Google Cloud
   Base URL: https://us-central1-aiplatform.googleapis.com

Available Models:
Model	Context Window	Training Data	Parameters	Best For
gemini-1.5-flash	1M tokens	Recent	Unknown	Fast, cost-effective tasks
gemini-1.5-pro	1M tokens	Recent	Unknown	Complex reasoning
gemini-pro	32K tokens	Recent	Unknown	General purpose
Technical Specifications:
Input Format: Text, Images, Audio, Video

Output Format: Text

Rate Limits: Project-based quotas

Supported Languages: 100+ languages

Max Output: 8,192 tokens

Use Cases:
Google Ecosystem Integration: Seamless GCP integration

Large Document Processing: 1M token context window

Multimodal Applications: Vision, audio, video processing

Enterprise Applications: GCP security and compliance

Real-time Applications: Low latency responses

3. Anthropic Claude
   Configuration Key: anthropic
   Provider: Anthropic
   Base URL: https://api.anthropic.com

Available Models:
Model	Context Window	Training Data	Parameters	Best For
claude-3-5-sonnet	200K tokens	Up to early 2024	Unknown	Balanced performance
claude-3-opus	200K tokens	Up to Aug 2023	Unknown	Complex reasoning
claude-3-sonnet	200K tokens	Up to Aug 2023	Unknown	Enterprise applications
claude-3-haiku	200K tokens	Up to Aug 2023	Unknown	Speed-focused tasks
Technical Specifications:
Input Format: Text, Images

Output Format: Text

Rate Limits: Tier-based rate limiting

Supported Languages: Multiple languages

Max Output: 4,096 tokens

Constitutional AI: Built-in safety mechanisms

Use Cases:
Long-form Content: Articles, reports, documentation

Complex Reasoning: Analytical tasks, problem-solving

Safety-focused Applications: Constitutional AI principles

Enterprise Applications: Reliability and consistency

Document Analysis: Legal, technical, academic documents

4. Mistral AI
   Configuration Key: mistral.ai
   Provider: Mistral AI
   Base URL: https://api.mistral.ai/v1

Available Models:
Model	Context Window	Training Data	Parameters	Best For
mistral-large-latest	32K tokens	Recent	Unknown	Complex tasks
mistral-small-latest	32K tokens	Recent	Unknown	Balanced tasks
mistral-tiny-latest	32K tokens	Recent	Unknown	Simple tasks
Technical Specifications:
Input Format: Text

Output Format: Text

Rate Limits: Request-based pricing

Supported Languages: Strong European language support

Max Output: 4,096 tokens

Architecture: Transformer-based with optimizations

Use Cases:
Multilingual Applications: European language expertise

Code Generation & Review: Programming tasks

Fast Response Applications: Low latency requirements

Cost-sensitive Deployments: Competitive pricing

European Market Focus: Localized content generation

5. Ollama (Local Models)
   Configuration Key: ollama
   Provider: Local Deployment
   Base URL: http://localhost:11434

Available Models:
Model	Context Window	Training Data	Parameters	Best For
llama3.1:8b	8K tokens	Up to Mar 2023	8B	General purpose
llama3.1:70b	8K tokens	Up to Mar 2023	70B	Complex tasks
llama3.1:405b	8K tokens	Up to Mar 2023	405B	Research
mistral	8K tokens	Recent	7B	Fast inference
codellama	16K tokens	Code datasets	7B-34B	Code generation
Technical Specifications:
Input Format: Text

Output Format: Text

Rate Limits: Hardware dependent

Supported Languages: Multiple (model dependent)

Hardware Requirements: Varies by model size

Deployment: Local, offline capable

Use Cases:
Offline Applications: No internet requirement

Data Privacy: Sensitive information processing

Custom Fine-tuning: Model customization

Development & Testing: Cost-free experimentation

Research & Education: Academic purposes