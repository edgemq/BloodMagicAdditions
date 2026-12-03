import sys, os, colorsys
from PIL import Image
src, out = sys.argv[1], sys.argv[2]
T = f"{src}/assets/ae2/textures"
TIERS = ["1m","4m","16m","64m","128m","256m","1024m","2048m"]
ACC = ["#ff2a2a","#ff8a1c","#ffe23a","#5cff6a","#3ad8ff","#ff5ad0","#a45aff","#ffffff"]
def rgb(h): return tuple(int(h[i:i+2],16) for i in (1,3,5))
def lum(p): return (0.299*p[0]+0.587*p[1]+0.114*p[2])/255
def tint(l, c, gain=1.0):
    return tuple(max(0,min(255,int(ch*l*gain))) for ch in c)
def body(p):
    # orange-copper housing -> dark "hellforged" metal with a blood tint
    l = lum(p)
    return (int(70+150*l), int(18+40*l), int(22+40*l))

housing = Image.open(f"{T}/item/fluid_cell_housing.png").convert("RGBA")
cell4k = Image.open(f"{T}/item/fluid_storage_cell_4k.png").convert("RGBA")
W,H = housing.size
os.makedirs(f"{out}/item", exist_ok=True); os.makedirs(f"{out}/block/drive/cells", exist_ok=True)

# accent mask: pixels where the 4k cell differs from the housing
mask = [[sum(abs(a-b) for a,b in zip(cell4k.getpixel((x,y))[:3], housing.getpixel((x,y))[:3]))>60 and cell4k.getpixel((x,y))[3]>0 for x in range(W)] for y in range(H)]
for t,c in zip(TIERS,ACC):
    im = Image.new("RGBA",(W,H))
    for y in range(H):
        for x in range(W):
            p = cell4k.getpixel((x,y))
            if p[3]==0: continue
            if mask[y][x]:
                q = tint(min(1.0, lum(p)*1.25), rgb(c))
            else:
                q = body(housing.getpixel((x,y)))
            im.putpixel((x,y), q+(p[3],))
    im.save(f"{out}/item/life_essence_storage_cell_{t}.png")

comp = Image.open(f"{T}/item/cell_component_256k.png").convert("RGBA")
for t,c in zip(TIERS,ACC):
    im = Image.new("RGBA",comp.size)
    for y in range(comp.size[1]):
        for x in range(comp.size[0]):
            p = comp.getpixel((x,y))
            if p[3]==0: continue
            r,g,b = p[:3]; h,s,v = colorsys.rgb_to_hsv(r/255,g/255,b/255)
            if s>0.25 and 0.5<h<0.7:   # blue lights -> tier color
                q = tint(min(1.0,v*1.15), rgb(c))
            elif v>0.55:                # light frame -> dark red metal
                q = (int(110+120*(v-0.55)/0.45*0.6), int(30+30*v), int(34+30*v))
            else:                       # dark details
                q = (int(40+60*v), int(12+20*v), int(14+20*v))
            im.putpixel((x,y), q+(p[3],))
    im.save(f"{out}/item/life_essence_cell_component_{t}.png")

drive = Image.open(f"{T}/block/drive/cells/256k_fluid_cell.png").convert("RGBA")
for t,c in zip(TIERS,ACC):
    im = Image.new("RGBA",drive.size); cc = rgb(c)
    for y in range(drive.size[1]):
        for x in range(drive.size[0]):
            p = drive.getpixel((x,y)); l = lum(p)
            q = tuple(int(0.35*body(p)[i] + 0.65*cc[i]*min(1,l*1.6)) for i in range(3))
            im.putpixel((x,y), q+(p[3],))
    im.save(f"{out}/block/drive/cells/life_essence_cell_{t}.png")
print("done")
