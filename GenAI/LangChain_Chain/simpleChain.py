from langchain_huggingface import ChatHuggingFace,HuggingFacePipeline,HuggingFaceEndpoint
from dotenv import load_dotenv
from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import StrOutputParser

load_dotenv()

# llm = HuggingFacePipeline.from_model_id(
#     model_id="TinyLlama/TinyLlama-1.1B-Chat-v1.0",
#     task='text-generation'
# )
# model = ChatHuggingFace(llm=llm)

llm = HuggingFaceEndpoint(
    repo_id="Qwen/Qwen3-Coder-Next",
    task='text-generation'
)
model = ChatHuggingFace(llm=llm)

template = PromptTemplate(
    template="Generate 5 interesting facts about {topic}.",
    input_variables=['topic']
)

parser = StrOutputParser()

chain = template | model | parser
result = chain.invoke({'topic':'Generative Ai'})
print(result)

chain.get_graph().print_ascii()