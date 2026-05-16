from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import StrOutputParser
from langchain_huggingface import HuggingFacePipeline,HuggingFaceEndpoint,ChatHuggingFace
from dotenv import load_dotenv

load_dotenv()

llm = HuggingFaceEndpoint(
    repo_id = "Qwen/Qwen3-Coder-Next",
    task="text-generation"
)

model = ChatHuggingFace(llm=llm)

prompt1 = PromptTemplate(
    template="generate a detailed report on {topic}",
    input_variables=['topic']
)

prompt2 = PromptTemplate(
    template='Generate 5 imp points from this report\n {report}',
    input_variables=['report']

)

parser = StrOutputParser()

chain = prompt1 | model | parser | prompt2 | model | parser

result = chain.invoke({'topic':'blackhole'})

print(result)
chain.get_graph().print_ascii()