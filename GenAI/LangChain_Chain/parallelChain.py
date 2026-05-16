from langchain_huggingface import HuggingFaceEndpoint,HuggingFacePipeline,ChatHuggingFace
from dotenv import load_dotenv
from langchain_core.output_parsers import StrOutputParser
from langchain_core.prompts import PromptTemplate
from langchain_core.runnables import RunnableParallel

load_dotenv()

# llm = HuggingFaceEndpoint(
#     repo_id="Qwen/Qwen3-Coder-Next",
#     task="text-generation"
# )
# model = ChatHuggingFace(llm=llm)

llm = HuggingFacePipeline.from_model_id(
    model_id="TinyLlama/TinyLlama-1.1B-Chat-v1.0",
    task="text-generation",
    pipeline_kwargs=dict(
        temperature= 0.5
    )
)

model = ChatHuggingFace(llm = llm)

prompt1 = PromptTemplate(
    template="Generate 10 lines notes on this topic \n{topic}",
    input_variables=['topic']
)

prompt2 = PromptTemplate(
    template="Generate a 10 ques quiz from this topic\n{topic}",
    input_variables=['topic']
)

prompt3 = PromptTemplate(
    template="Generate a document by merging these notes and quiz\n {quiz} {notes}",
    input_variables=['quiz','notes']
)

parser = StrOutputParser()

parallel_chain = RunnableParallel({
    'notes':prompt1 | model | parser,
    'quiz':prompt2 | model| parser
})

merge_chain = prompt3| model | parser
chain = parallel_chain | merge_chain

result = chain.invoke({'topic':'unemployment in india'})
print(result)

chain.get_graph().print_ascii()