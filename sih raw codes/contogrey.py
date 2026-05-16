pip install pillow

from PIL import Image

def convert_to_grayscale(input_image_path, output_image_path):
    # Open the input image
    image = Image.open(input_image_path)
    
    # Convert the image to grayscale using the Luminance method
    grayscale_image = image.convert('L')
    
    # Save the grayscale image
    grayscale_image.save(output_image_path)

# Example usage
input_image_path = 'sample.jfif'
output_image_path = 'output.jpg'
convert_to_grayscale(input_image_path, output_image_path)