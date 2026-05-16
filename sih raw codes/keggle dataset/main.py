# import kaggle

# kaggle.api.authenticate()
# #The API is simplest to access via kaggle.api object. 
# #I will do that for the rest of this notebook, but you could just as well assign it to something shorter if you like
# # kaggle.api.dataset_download_file("requiemonk/sentinel12-image-pairs-segregated-by-terrain", f"v_2/agri/s2/ROIs1868_summer_s2_59_p105.png", "./dataset/colorised/")

# for i in range(44,500):
#     kaggle.api.dataset_download_file("requiemonk/sentinel12-image-pairs-segregated-by-terrain", f"v_2/agri/s2/ROIs1868_summer_s2_59_p{i+1000}.png", "./dataset/colorised/")
import kaggle
import os
import requests

kaggle.api.authenticate()
dataset_name = "requiemonk/sentinel12-image-pairs-segregated-by-terrain"
destination_path = "./dataset/colorised/"

# List files to verify file paths
try:
    files = kaggle.api.dataset_list_files(dataset_name)
    available_files = {file.name for file in files.files}  # Adjusting for ListFilesResult
except requests.exceptions.HTTPError as e:
    print(f"Failed to list files: {e}")
    available_files = set()
except Exception as e:
    print(f"An unexpected error occurred while listing files: {e}")
    available_files = set()

for i in range(44, 500):
    file_name = f"v_2/agri/s2/ROIs1868_summer_s2_59_p{i+1000}.png"
    if file_name in available_files:
        try:
            kaggle.api.dataset_download_file(dataset_name, file_name, destination_path)
            print(f"Successfully downloaded {file_name}")
        except requests.exceptions.HTTPError as e:
            print(f"Failed to download {file_name}: {e}")
        except Exception as e:
            print(f"An error occurred: {e}")
    else:
        print(f"File {file_name} does not exist in the dataset.")
