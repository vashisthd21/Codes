from langchain_huggingface import ChatHuggingFace,HuggingFaceEndpoint
from dotenv import load_dotenv
from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import StrOutputParser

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

parser = StrOutputParser()

chain = template1 | llmModel | parser | template2 | llmModel | parser

result = chain.invoke({'topic': "Generative Ai"})
print(result)