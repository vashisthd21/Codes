from langchain_huggingface import ChatHuggingFace,HuggingFaceEndpoint
from dotenv import load_dotenv
from langchain_core.prompts import PromptTemplate

load_dotenv()

llm = HuggingFaceEndpoint(
    repo_id="Qwen/Qwen3-Coder-Next",
    task='text-generation'
)

llmModel = ChatHuggingFace(llm = llm)

template1 = PromptTemplate(
    template="Provide a detailed report on the given topic.\n Topic is {topic}",
    input_variables=['topic']
)

template2 = PromptTemplate(
    template="Provide a 5 line detailed summary on the following text.\n Text is {text}",
    input_variables=['text']
)

prompt1 = template1.invoke({'topic':"Generative AI"})
result1 = llmModel.invoke(prompt1)
prompt2 = template2.invoke({'text':result1})
result2 = llmModel.invoke(prompt2)
# print(result1)
print(result2.content)
print("running")