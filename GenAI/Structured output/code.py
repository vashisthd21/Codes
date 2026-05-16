from typing import TypedDict

class Person(TypedDict):
    name : str
    age: int

new_person : Person = {'name':'Radhika Jindal','age':'20'}

print(new_person)

new_person : Person = {'name':'Deepak','age':21}

print(new_person)


from langchain_openai import ChatOpenAI
from typing import TypedDict,Annotated,Optional,Literal
from dotenv import load_dotenv

load_dotenv()

model = ChatOpenAI()

# schema
class Review(TypedDict):
    summary:str
    sentiment: Annotated[Literal['pos','neg'],'Generate sentiment of review']

    key_themes: Annotated[list[str],'write all key themes discussed in the review']
    pros: Annotated[Optional[list[str]],'write down all the pros inside the list']
    cons: Annotated[Optional[list[str]],'write down all the cons inside the list']

structured_model = model.with_structured_output(Review)

result = structured_model.invoke("Product is great but not durable")

print(type(result))
print(result)
print(result['summary'])
print(result['sentiment'])
