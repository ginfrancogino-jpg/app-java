from PIL import Image, ImageDraw, ImageFont
import sys

# Create 512x512 image
img = Image.new('RGB', (512, 512), color='#667eea')

# Add gradient effect
draw = ImageDraw.Draw(img)
for i in range(512):
    r = int(102 + (118 - 102) * i / 512)
    g = int(126 + (75 - 126) * i / 512)
    b = int(234 + (162 - 234) * i / 512)
    draw.line([(0, i), (512, i)], fill=(r, g, b))

# Draw rounded rectangle
from PIL import ImageDraw
mask = Image.new('L', (512, 512), 0)
mask_draw = ImageDraw.Draw(mask)
mask_draw.rounded_rectangle([(0, 0), (512, 512)], radius=100, fill=255)

# Apply mask
rounded = Image.new('RGB', (512, 512), (0, 0, 0))
rounded.paste(img, (0, 0), mask)

# Add text
try:
    font = ImageFont.truetype("/System/Library/Fonts/Helvetica.ttc", 200)
except:
    font = ImageFont.load_default()

text_draw = ImageDraw.Draw(rounded)
text_draw.text((256, 280), "T", font=font, fill='white', anchor='mm')

# Add green dot
text_draw.ellipse([(216, 110), (296, 190)], fill='#4ade80')

# Save
rounded.save('tintme-icon.png')
print("Icon created: tintme-icon.png")
