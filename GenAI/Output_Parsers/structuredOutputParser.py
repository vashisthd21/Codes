from langchain_huggingface import ChatHuggingFace,HuggingFaceEndpoint
from dotenv import load_dotenv
from langchain_core.prompts import PromptTemplate
from langchain_core.output_parsers import JsonOutputParser

from pydantic import BaseModel, Field

load_dotenv()

llm = HuggingFaceEndpoint(
    repo_id="Qwen/Qwen3-Coder-Next",
    task='text-generation'
)
llmModel = ChatHuggingFace(llm=llm)

class GenAI(BaseModel):
    fact1: str = Field(description='Fact 1 about the topic')
    fact2: str = Field(description='Fact 2 about the topic')
    fact3: str = Field(description='Fact 3 about the topic')

parser = JsonOutputParser(pydantic_object=GenAI)

template = PromptTemplate(
    template='Give 3 facts about {topic}. \n{format_instruction}',
    input_variables=['topic'],
    partial_variables={"format_instruction":parser.get_format_instructions()}
)

# prompt = template.invoke({'topic':'Generative AI'})
# result = llmModel.invoke(prompt)
# finalResult = parser.parse(result.content)
# print(finalResult)

chain = template | llmModel | parser
finalResult = chain.invoke({'topic':"Generative AI"})
print(finalResult)