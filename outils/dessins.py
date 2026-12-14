# Bibliothèque de dessins de «Ma Petite Vie».
# Chaque partie = liste de primitives en coordonnées 0..1. Les couleurs peuvent être des
# «emplacements» (PEAU, CHEV, HAUT, YEUX, ACC, ANI…) remplis à l'exécution.
# Ce script dessine un aperçu (cairo) ET génère le code Kotlin identique.
import cairocffi as cairo, math, sys

# ---------- helpers de construction ----------
def C(cx,cy,r,col): return ('c',cx,cy,r,col)
def O(x,y,w,h,col): return ('o',x,y,w,h,col)
def R(x,y,w,h,rad,col): return ('r',x,y,w,h,rad,col)
def P(cmds,col,w=0): return ('p',cmds,col,w)
def A(cx,cy,r,a0,sw,w,col): return ('a',cx,cy,r,a0,sw,w,col)
def M(x,y): return ('M',x,y)
def L(x,y): return ('L',x,y)
def Cu(a,b,c,d,e,f): return ('C',a,b,c,d,e,f)
Z=('Z',)

# ---------- tête ----------
TETE = [
    O(.255,.24,.07,.13,'PEAU'), O(.675,.24+0,.07,.13,'PEAU'),          # oreilles (repositionnées plus bas)
]
TETE = [O(.245,.40,.075,.12,'PEAU'), O(.68,.40,.075,.12,'PEAU'),
        O(.27,.17,.46,.53,'PEAU'),
        O(.32,.52,.08,.045,'JOUE'), O(.60,.52,.08,.045,'JOUE')]
NEZ = [P([M(.49,.47),Cu(.48,.5,.5,.51,.52,.5)],'PEAU2',.014)]
SOURCILS = [P([M(.36,.355),Cu(.38,.34,.42,.34,.44,.35)],'CHEV2',.016), P([M(.56,.35),Cu(.58,.34,.62,.34,.64,.355)],'CHEV2',.016)]

YEUX = {
 0: [O(.355,.38,.08,.09,'#FFFFFF'),O(.565,.38,.08,.09,'#FFFFFF'),C(.4,.43,.032,'YEUX'),C(.61,.43,.032,'YEUX'),
     C(.4,.43,.016,'#1B1B1B'),C(.61,.43,.016,'#1B1B1B'),C(.41,.418,.009,'#FFFFFF'),C(.62,.418,.009,'#FFFFFF')],
 1: [C(.4,.43,.022,'#2B1B12'),C(.6,.43,.022,'#2B1B12'),C(.407,.423,.007,'#FFFFFF'),C(.607,.423,.007,'#FFFFFF')],
 2: [A(.4,.44,.032,200,140,.016,'#2B1B12'),A(.6,.44,.032,200,140,.016,'#2B1B12')],
 3: [O(.355,.38,.08,.09,'#FFFFFF'),O(.565,.38,.08,.09,'#FFFFFF'),C(.4,.43,.03,'YEUX'),C(.61,.43,.03,'YEUX'),
     C(.4,.43,.015,'#1B1B1B'),C(.61,.43,.015,'#1B1B1B'),C(.41,.418,.008,'#FFFFFF'),C(.62,.418,.008,'#FFFFFF'),
     P([M(.35,.39),L(.33,.37)],'#1B1B1B',.012),P([M(.37,.38),L(.36,.355)],'#1B1B1B',.012),
     P([M(.65,.39),L(.67,.37)],'#1B1B1B',.012),P([M(.63,.38),L(.64,.355)],'#1B1B1B',.012)],
}
BOUCHE = {
 0: [P([M(.43,.57),Cu(.46,.61,.54,.61,.57,.57)],'#7A2E1F',.018)],
 1: [P([M(.42,.555),Cu(.45,.64,.55,.64,.58,.555),Z],'#7A2E1F'),P([M(.455,.6),Cu(.48,.625,.52,.625,.545,.6),Z],'#E57373')],
 2: [O(.475,.56,.05,.045,'#7A2E1F')],
}
# ---------- cheveux (ARRIÈRE = derrière la tête, AVANT = devant) ----------
CH_AR = {
 0: [], 1: [],
 2: [R(.24,.2,.52,.48,.12,'CHEV')],
 3: [O(.6,.22,.3,.16,'CHEV'), O(.72,.3,.16,.36,'CHEV'), C(.66,.27,.035,'ACC')],
 4: [O(.12,.36,.2,.26,'CHEV'), O(.68,.36,.2,.26,'CHEV'), C(.27,.38,.03,'ACC'), C(.73,.38,.03,'ACC')],
 5: [R(.22,.2,.56,.66,.14,'CHEV')],
 6: [C(.32,.28,.13,'CHEV'),C(.5,.2,.15,'CHEV'),C(.68,.28,.13,'CHEV'),C(.26,.45,.11,'CHEV'),C(.74,.45,.11,'CHEV')],
 7: [C(.5,.13,.1,'CHEV')],
 8: [R(.25,.25,.5,.3,.1,'CHEV')] + [C(.27,.6+i*.08,.045,'CHEV') for i in range(4)] + [C(.73,.6+i*.08,.045,'CHEV') for i in range(4)]
      + [C(.27,.9,.03,'ACC'),C(.73,.9,.03,'ACC')],
 9: [], 10: [R(.25,.2,.5,.36,.12,'CHEV')],
}
CH_AV = {
 0: [P([M(.27,.36),Cu(.26,.14,.74,.14,.73,.36),Cu(.66,.28,.42,.24,.27,.36),Z],'CHEV')],
 1: [P([M(.27,.36),L(.3,.16),L(.36,.27),L(.42,.12),L(.48,.25),L(.55,.11),L(.6,.25),L(.67,.14),L(.73,.36),Cu(.62,.27,.4,.27,.27,.36),Z],'CHEV')],
 2: [P([M(.26,.42),Cu(.24,.14,.76,.14,.74,.42),L(.7,.42),Cu(.68,.33,.32,.33,.3,.42),Z],'CHEV')],
 3: [P([M(.27,.36),Cu(.26,.13,.74,.13,.73,.36),Cu(.6,.25,.4,.25,.27,.36),Z],'CHEV')],
 4: [P([M(.27,.38),Cu(.26,.13,.74,.13,.73,.38),Cu(.62,.27,.38,.27,.27,.38),Z],'CHEV'),P([M(.5,.16),L(.5,.29)],'CHEV2',.012)],
 5: [P([M(.26,.44),Cu(.24,.13,.76,.13,.74,.44),Cu(.66,.24,.36,.24,.26,.44),Z],'CHEV')],
 6: [C(.36,.24,.085,'CHEV'),C(.5,.2,.09,'CHEV'),C(.64,.24,.085,'CHEV'),C(.29,.33,.06,'CHEV'),C(.71,.33,.06,'CHEV')],
 7: [P([M(.27,.36),Cu(.26,.15,.74,.15,.73,.36),Cu(.62,.26,.38,.26,.27,.36),Z],'CHEV'),C(.5,.12,.035,'ACC')],
 8: [P([M(.27,.37),Cu(.26,.14,.74,.14,.73,.37),Cu(.62,.27,.38,.27,.27,.37),Z],'CHEV')],
 9: [P([M(.47,.2),Cu(.44,.12,.56,.1,.55,.17),Cu(.54,.21,.5,.2,.5,.18)],'CHEV',.02)],
 10: [P([M(.26,.4),Cu(.24,.13,.76,.13,.74,.4),Cu(.7,.28,.55,.2,.44,.2),Cu(.38,.26,.3,.3,.26,.4),Z],'CHEV')],
}
NOMS_COIFFURE = ["Court","Hérissé","Carré","Queue de cheval","Couettes","Longs","Bouclés","Chignon","Tresses","Bébé","Raie sur le côté"]

# ---------- haut du corps ----------
EPAULES = [P([M(.14,1.02),Cu(.16,.82,.3,.77,.5,.77),Cu(.7,.77,.84,.82,.86,1.02),Z],'HAUT')]
COU = [R(.44,.64,.12,.15,.03,'PEAU')]
HAUT = {
 0: EPAULES + [P([M(.42,.78),Cu(.45,.83,.55,.83,.58,.78)],'HAUT2',.018)],
 1: EPAULES + [P([M(.41,.775),L(.5,.86),L(.46,.775),Z],'#FFFFFF'),P([M(.59,.775),L(.5,.86),L(.54,.775),Z],'#FFFFFF'),C(.5,.9,.012,'HAUT2'),C(.5,.96,.012,'HAUT2')],
 2: EPAULES + [R(.41,.73,.18,.07,.03,'HAUT2')],
 3: [P([M(.14,1.02),Cu(.16,.82,.3,.77,.5,.77),Cu(.7,.77,.84,.82,.86,1.02),Z],'#FFFFFF'), R(.3,.86,.4,.2,.03,'HAUT'), R(.31,.78,.06,.12,.02,'HAUT'), R(.63,.78,.06,.12,.02,'HAUT'), C(.34,.88,.014,'ACC'), C(.66,.88,.014,'ACC')],
 4: [O(.3,.7,.4,.14,'HAUT2')] + EPAULES + [P([M(.44,.8),L(.43,.92)],'#FFFFFF',.01),P([M(.56,.8),L(.57,.92)],'#FFFFFF',.01)],
 5: EPAULES + [O(.38,.75,.12,.07,'#FFFFFF'),O(.5,.75,.12,.07,'#FFFFFF')],
}
NOMS_HAUT = ["T-shirt","Chemise","Pull","Salopette","Sweat à capuche","Robe à col"]

ACCESSOIRE = {
 0: [],
 1: [A(.4,.43,.06,0,360,.014,'#3E2723'),A(.6,.43,.06,0,360,.014,'#3E2723'),P([M(.46,.43),L(.54,.43)],'#3E2723',.014)],
 2: [P([M(.66,.2),L(.6,.14),L(.6,.27),Z],'ACC'),P([M(.66,.2),L(.73,.13),L(.73,.27),Z],'ACC'),C(.665,.2,.022,'ACC2')],
 3: [P([M(.26,.33),Cu(.26,.1,.74,.1,.74,.33),Z],'ACC'),R(.48,.27,.34,.07,.035,'ACC2'),C(.5,.13,.018,'ACC2')],
 4: [P([M(.28,.3),Cu(.33,.16,.67,.16,.72,.3)],'ACC',.035)],
 5: [C(.28,.53,.018,'ACC'),C(.72,.53,.018,'ACC')],
 6: [P([M(.25,.35),Cu(.24,.07,.76,.07,.75,.35),Z],'ACC'),R(.23,.3,.54,.08,.03,'ACC2'),C(.5,.09,.04,'ACC2')],
 7: [C(.33,.22,.025,'ACC'),C(.36,.19,.025,'ACC'),C(.36,.25,.025,'ACC'),C(.39,.22,.025,'ACC'),C(.36,.22,.018,'#FFEB3B')],
}
NOMS_ACC = ["Rien","Lunettes","Nœud","Casquette","Bandeau","Boucles d'oreilles","Bonnet","Fleur"]

# rides pour les mamies/papis
RIDES = [P([M(.33,.47),L(.31,.49)],'PEAU2',.008),P([M(.67,.47),L(.69,.49)],'PEAU2',.008),P([M(.42,.31),L(.58,.31)],'PEAU2',.007)]
TETINE = [C(.5,.59,.04,'ACC'),O(.465,.575,.07,.03,'#FFFFFF')]

# ---------- animaux ----------
ANIMAUX = {
 'Chien': [O(.2,.55,.6,.4,'ANI'),O(.22,.2,.56,.48,'ANI'),O(.13,.22,.17,.34,'ANI2'),O(.7,.22,.17,.34,'ANI2'),
           C(.4,.4,.035,'#1B1B1B'),C(.6,.4,.035,'#1B1B1B'),C(.41,.39,.01,'#FFFFFF'),C(.61,.39,.01,'#FFFFFF'),O(.38,.47,.24,.17,'#FFF3E0'),
           O(.45,.47,.1,.07,'#3E2723'),P([M(.5,.55),L(.5,.59)],'#3E2723',.012),P([M(.44,.59),Cu(.47,.62,.53,.62,.56,.59)],'#3E2723',.012),R(.42,.62,.16,.05,.02,'#E53935')],
 'Chat': [O(.22,.55,.56,.4,'ANI'),P([M(.24,.35),L(.27,.08),L(.42,.24),Z],'ANI'),P([M(.76,.35),L(.73,.08),L(.58,.24),Z],'ANI'),O(.22,.18,.56,.48,'ANI'),
          P([M(.29,.3),L(.3,.16),L(.38,.25),Z],'#F8BBD0'),P([M(.71,.3),L(.7,.16),L(.62,.25),Z],'#F8BBD0'),
          O(.35,.36,.08,.1,'#9CCC65'),O(.57,.36,.08,.1,'#9CCC65'),O(.38,.37,.02,.08,'#1B1B1B'),O(.6,.37,.02,.08,'#1B1B1B'),
          P([M(.47,.5),L(.53,.5),L(.5,.53),Z],'#F48FB1'),P([M(.5,.53),Cu(.48,.57,.45,.57,.44,.55)],'#3E2723',.01),P([M(.5,.53),Cu(.52,.57,.55,.57,.56,.55)],'#3E2723',.01),
          P([M(.3,.5),L(.16,.47)],'#3E2723',.006),P([M(.3,.53),L(.16,.55)],'#3E2723',.006),P([M(.7,.5),L(.84,.47)],'#3E2723',.006),P([M(.7,.53),L(.84,.55)],'#3E2723',.006)],
 'Lapin': [O(.3,.03,.13,.36,'ANI'),O(.57,.03,.13,.36,'ANI'),O(.33,.07,.07,.27,'#F8BBD0'),O(.6,.07,.07,.27,'#F8BBD0'),O(.24,.55,.52,.4,'ANI'),O(.25,.24,.5,.44,'ANI'),
           C(.4,.43,.03,'#1B1B1B'),C(.6,.43,.03,'#1B1B1B'),C(.41,.42,.009,'#FFFFFF'),C(.61,.42,.009,'#FFFFFF'),O(.47,.51,.06,.04,'#F48FB1'),R(.46,.57,.08,.06,.01,'#FFFFFF')],
 'Hamster': [O(.15,.3,.7,.62,'ANI'),C(.28,.3,.07,'ANI2'),C(.72,.3,.07,'ANI2'),O(.3,.55,.4,.35,'#FFF3E0'),C(.4,.5,.03,'#1B1B1B'),C(.6,.5,.03,'#1B1B1B'),
             C(.41,.49,.009,'#FFFFFF'),C(.61,.49,.009,'#FFFFFF'),C(.5,.58,.02,'#F48FB1'),O(.24,.58,.1,.07,'#F8BBD0'),O(.66,.58,.1,.07,'#F8BBD0')],
 'Poisson': [O(.15,.3,.58,.42,'ANI'),P([M(.68,.51),L(.92,.3),L(.92,.72),Z],'ANI2'),P([M(.36,.31),L(.48,.16),L(.56,.32),Z],'ANI2'),
             C(.3,.46,.05,'#FFFFFF'),C(.3,.46,.025,'#1B1B1B'),P([M(.2,.58),Cu(.24,.62,.28,.62,.3,.58)],'#3E2723',.012),
             C(.12,.2,.03,'#B3E5FC'),C(.08,.1,.02,'#B3E5FC')],
 'Cheval': [O(.25,.62,.5,.36,'ANI'),P([M(.3,.2),L(.33,.04),L(.41,.17),Z],'ANI'),P([M(.7,.2),L(.67,.04),L(.59,.17),Z],'ANI'),
            O(.3,.1,.4,.66,'ANI'),O(.33,.52,.34,.26,'ANI2'),C(.43,.66,.022,'#3E2723'),C(.57,.66,.022,'#3E2723'),
            C(.37,.34,.032,'#1B1B1B'),C(.63,.34,.032,'#1B1B1B'),C(.375,.33,.01,'#FFFFFF'),C(.635,.33,.01,'#FFFFFF'),
            P([M(.42,.12),Cu(.46,.02,.54,.02,.58,.12),Cu(.56,.2,.44,.2,.42,.12),Z],'CRIN'),P([M(.47,.16),L(.5,.27),L(.53,.16)],'CRIN',.03),
            P([M(.47,.22),L(.53,.22)],'#FFFFFF',.025)],
 'Tortue': [O(.08,.45,.26,.24,'#9CCC65'),O(.18,.35,.66,.46,'ANI'),P([M(.3,.58),L(.72,.58)],'ANI2',.02),P([M(.4,.4),L(.4,.75)],'ANI2',.02),P([M(.6,.4),L(.6,.75)],'ANI2',.02),
            O(.22,.72,.12,.14,'#9CCC65'),O(.64,.72,.12,.14,'#9CCC65'),C(.16,.53,.025,'#1B1B1B'),C(.165,.52,.008,'#FFFFFF')],
 'Oiseau': [O(.25,.25,.5,.55,'ANI'),O(.28,.5,.3,.25,'ANI2'),C(.42,.4,.035,'#1B1B1B'),C(.43,.39,.01,'#FFFFFF'),
            P([M(.6,.38),L(.78,.44),L(.6,.5),Z],'#FFB300'),P([M(.4,.8),L(.38,.92)],'#FFB300',.015),P([M(.55,.8),L(.57,.92)],'#FFB300',.015),
            P([M(.42,.25),L(.46,.14),L(.5,.25),Z],'ANI2')],
}

# ---------- aperçu cairo ----------
def hexc(h): h=h.lstrip('#'); return (int(h[0:2],16)/255,int(h[2:4],16)/255,int(h[4:6],16)/255)
def dessiner(c, prims, s, ox, oy, couleurs):
    P_=lambda x,y:(ox+x*s,oy+y*s)
    def col(n): return hexc(couleurs.get(n,n) if not n.startswith('#') else n)
    for e in prims:
        t=e[0]
        if t=='c': c.new_path(); c.arc(*P_(e[1],e[2]),e[3]*s,0,2*math.pi); c.set_source_rgb(*col(e[4])); c.fill()
        elif t=='o':
            c.save(); c.translate(*P_(e[1]+e[3]/2,e[2]+e[4]/2)); c.scale(e[3]*s/2,e[4]*s/2); c.new_path(); c.arc(0,0,1,0,2*math.pi); c.restore(); c.set_source_rgb(*col(e[5])); c.fill()
        elif t=='r':
            x,y=P_(e[1],e[2]); w,h,r=e[3]*s,e[4]*s,min(e[5]*s,e[3]*s/2,e[4]*s/2); c.new_path()
            c.arc(x+w-r,y+r,r,-math.pi/2,0); c.arc(x+w-r,y+h-r,r,0,math.pi/2); c.arc(x+r,y+h-r,r,math.pi/2,math.pi); c.arc(x+r,y+r,r,math.pi,1.5*math.pi); c.close_path()
            c.set_source_rgb(*col(e[6])); c.fill()
        elif t=='p':
            c.new_path()
            for cmd in e[1]:
                if cmd[0]=='M': c.move_to(*P_(cmd[1],cmd[2]))
                elif cmd[0]=='L': c.line_to(*P_(cmd[1],cmd[2]))
                elif cmd[0]=='C': c.curve_to(*P_(cmd[1],cmd[2]),*P_(cmd[3],cmd[4]),*P_(cmd[5],cmd[6]))
                else: c.close_path()
            c.set_source_rgb(*col(e[2]))
            if e[3]==0: c.fill()
            else: c.set_line_width(e[3]*s); c.set_line_cap(cairo.LINE_CAP_ROUND); c.set_line_join(cairo.LINE_JOIN_ROUND); c.stroke()
        elif t=='a':
            c.new_path(); c.set_source_rgb(*col(e[7])); c.set_line_width(e[6]*s); c.set_line_cap(cairo.LINE_CAP_ROUND)
            c.arc(*P_(e[1],e[2]),e[3]*s,math.radians(e[4]),math.radians(e[4]+e[5])); c.stroke()

# l'âge change les proportions (même logique que le Kotlin)
def groupe(age): return 0 if age<3 else 1 if age<13 else 2 if age<18 else 3 if age<60 else 4
TETE_ECH=[1.14,1.06,1.0,0.96,0.96]; TETE_DY=[.06,.03,0,-.01,-.01]; CORPS_ECH=[.78,.88,.95,1,1]

def perso(c, ap, age, s, ox, oy):
    g=groupe(age)
    coul=dict(ap['couleurs'])
    if g==4: coul['CHEV']='#E0E0E0'; coul['CHEV2']='#9E9E9E'
    coif = 9 if g==0 else ap['coiffure']
    acc = ap['acc'] if g>0 or ap['acc'] in (2,6) else 0
    haut = 0 if g==0 else ap['haut']
    # corps : mis à l'échelle depuis le bas
    k=CORPS_ECH[g]; bx=ox+s*(1-k)/2; by=oy+s*(1-k)
    dessiner(c, CH_AR[coif] if coif in (5,8) else [], s, ox+(s-s*TETE_ECH[g])/2, oy+s*TETE_DY[g]+(s-s*TETE_ECH[g])*.44, coul) if False else None
    th=s*TETE_ECH[g]; tx=ox+(s-th)/2; ty=oy+s*TETE_DY[g]+(s-th)*.44
    dessiner(c, CH_AR[coif], th, tx, ty, coul)
    dessiner(c, HAUT[haut], s*k, bx, by, coul)
    dessiner(c, COU, s*k, bx, by, coul)
    parts = TETE+NEZ+SOURCILS+YEUX[ap['yeux']]+BOUCHE[ap['bouche']]+(RIDES if g==4 else [])+(TETINE if g==0 else [])+CH_AV[coif]+ACCESSOIRE[acc]
    dessiner(c, parts, th, tx, ty, coul)

def couleurs(peau,peau2,chev,chev2,haut,haut2,yeux,acc,acc2,joue):
    return dict(PEAU=peau,PEAU2=peau2,CHEV=chev,CHEV2=chev2,HAUT=haut,HAUT2=haut2,YEUX=yeux,ACC=acc,ACC2=acc2,JOUE=joue)

if __name__=='__main__' and len(sys.argv)==1:
    S=150
    surf=cairo.ImageSurface(cairo.FORMAT_RGB24,S*8+90,S*4+60); c=cairo.Context(surf); c.set_source_rgb(.85,.93,1); c.paint()
    exemples=[
     (dict(coiffure=4,yeux=0,bouche=1,haut=3,acc=2,couleurs=couleurs('#F5D0B5','#D9A98A','#5D4037','#3E2723','#E91E63','#AD1457','#4CAF50','#FFEB3B','#F57F17','#F8BBD0')),7),
     (dict(coiffure=0,yeux=1,bouche=0,haut=1,acc=1,couleurs=couleurs('#8D5524','#6B3E1A','#1B1B1B','#000000','#1976D2','#0D47A1','#3E2723','#FFC107','#FF8F00','#C77B58')),35),
     (dict(coiffure=5,yeux=3,bouche=0,haut=5,acc=5,couleurs=couleurs('#F1C27D','#C99A5B','#FDD835','#C6A700','#7E57C2','#4527A0','#2196F3','#FFD54F','#FFA000','#F4A6A0')),33),
     (dict(coiffure=6,yeux=0,bouche=1,haut=4,acc=0,couleurs=couleurs('#5C3A21','#3E2716','#2B1B12','#1B0F08','#43A047','#2E7D32','#3E2723','#FFC107','#FF8F00','#A0522D')),12),
     (dict(coiffure=7,yeux=2,bouche=0,haut=2,acc=1,couleurs=couleurs('#FFE0BD','#E0B894','#8D6E63','#5D4037','#26A69A','#00796B','#795548','#FFC107','#FF8F00','#F8BBD0')),70),
     (dict(coiffure=1,yeux=0,bouche=2,haut=0,acc=3,couleurs=couleurs('#E0AC69','#B9864A','#FF7043','#D84315','#FFB300','#FF6F00','#4CAF50','#E53935','#B71C1C','#F4A6A0')),9),
     (dict(coiffure=8,yeux=3,bouche=1,haut=5,acc=7,couleurs=couleurs('#A86B3C','#7D4C27','#1B0F08','#000000','#EC407A','#AD1457','#3E2723','#FF4081','#C51162','#C77B58')),15),
     (dict(coiffure=3,yeux=0,bouche=0,haut=0,acc=6,couleurs=couleurs('#F5D0B5','#D9A98A','#FBC02D','#F57F17','#29B6F6','#0277BD','#42A5F5','#E53935','#FFFFFF','#F8BBD0')),1),
    ]
    for i,(ap,age) in enumerate(exemples):
        perso(c,ap,age,S,10+i*(S+10),10)
    # même perso à différents âges
    ap=exemples[0][0]
    for i,age in enumerate([1,5,10,15,25,40,65,80]):
        perso(c,ap,age,S,10+i*(S+10),S+20)
    for i,(nom,prims) in enumerate(ANIMAUX.items()):
        dessiner(c,prims,S,10+i*(S+10),2*S+40,dict(CRIN='#3E2723',ANI=['#C68642','#FF9800','#EEEEEE','#FFCC80','#FF7043','#795548','#8D6E63','#4FC3F7'][i],ANI2=['#8D5524','#E65100','#BDBDBD','#FFB74D','#BF360C','#4E342E','#5D4037','#0288D1'][i]))
    for i in range(11):
        ap2=dict(exemples[i%8][0]); ap2['coiffure']=i; ap2['acc']=0
        perso(c,ap2,25,S*0.7,10+i*(S*0.7+6),3*S+50)
    surf.write_to_png('apercu.png')

# ---------- génération du Kotlin ----------
SLOTS={'PEAU':'c.peau','PEAU2':'c.peau2','CHEV':'c.chev','CHEV2':'c.chev2','HAUT':'c.haut','HAUT2':'c.haut2','YEUX':'c.yeux',
       'ACC':'c.acc','ACC2':'c.acc2','JOUE':'c.joue','ANI':'c.ani','ANI2':'c.ani2','CRIN':'c.crin'}
def kcol(n): return SLOTS[n] if not n.startswith('#') else "Color(0xFF"+n.lstrip('#').upper()+")"
def f(v): return f"{v:g}f"
def kprims(prims, ind="        "):
    out=[]
    for e in prims:
        t=e[0]
        if t=='c': out.append(f"{ind}drawCircle({kcol(e[4])}, {f(e[3])} * s, Offset({f(e[1])} * s, {f(e[2])} * s))")
        elif t=='o': out.append(f"{ind}drawOval({kcol(e[5])}, Offset({f(e[1])} * s, {f(e[2])} * s), Size({f(e[3])} * s, {f(e[4])} * s))")
        elif t=='r': out.append(f"{ind}drawRoundRect({kcol(e[6])}, Offset({f(e[1])} * s, {f(e[2])} * s), Size({f(e[3])} * s, {f(e[4])} * s), CornerRadius({f(min(e[5],e[3]/2,e[4]/2))} * s))")
        elif t=='p':
            cmds=[]
            for cmd in e[1]:
                if cmd[0]=='M': cmds.append(f"moveTo({f(cmd[1])} * s, {f(cmd[2])} * s)")
                elif cmd[0]=='L': cmds.append(f"lineTo({f(cmd[1])} * s, {f(cmd[2])} * s)")
                elif cmd[0]=='C': cmds.append(f"cubicTo({f(cmd[1])} * s, {f(cmd[2])} * s, {f(cmd[3])} * s, {f(cmd[4])} * s, {f(cmd[5])} * s, {f(cmd[6])} * s)")
                else: cmds.append("close()")
            st="" if e[3]==0 else f", style = Stroke({f(e[3])} * s, cap = StrokeCap.Round, join = StrokeJoin.Round)"
            out.append(f"{ind}drawPath(Path().apply {{ {'; '.join(cmds)} }}, {kcol(e[2])}{st})")
        elif t=='a':
            out.append(f"{ind}drawArc({kcol(e[7])}, {f(e[4])}, {f(e[5])}, false, Offset({f(e[1]-e[3])} * s, {f(e[2]-e[3])} * s), Size({f(2*e[3])} * s, {f(2*e[3])} * s), style = Stroke({f(e[6])} * s, cap = StrokeCap.Round))")
    return out
def kwhen(nom, d):
    out=[f"fun DrawScope.{nom}(i: Int, c: Couleurs, s: Float) {{", "    when (i) {"]
    for k,v in d.items():
        out.append(f"        {k} -> {{"); out+=kprims(v,"            "); out.append("        }")
    out+=["    }","}",""]; return out
def klist(nom, prims):
    return [f"fun DrawScope.{nom}(c: Couleurs, s: Float) {{"]+kprims(prims,"    ")+["}",""]
def kotlin():
    o=["package com.mapetitevie.app","","import androidx.compose.ui.geometry.*","import androidx.compose.ui.graphics.*","import androidx.compose.ui.graphics.drawscope.*","",
       "// GÉNÉRÉ par outils/dessins.py — ne pas modifier à la main.","",
       "val NomsCoiffure = listOf("+", ".join('"'+n+'"' for n in NOMS_COIFFURE)+")",
       "val NomsHaut = listOf("+", ".join('"'+n+'"' for n in NOMS_HAUT)+")",
       "val NomsAccessoire = listOf("+", ".join('"'+n+'"' for n in NOMS_ACC)+")",
       "val NomsAnimaux = listOf("+", ".join('"'+n+'"' for n in ANIMAUX)+")",
       f"const val NB_YEUX = {len(YEUX)}", f"const val NB_BOUCHES = {len(BOUCHE)}",""]
    o+=klist("dTete",TETE+NEZ); o+=klist("dSourcils",SOURCILS); o+=klist("dRides",RIDES); o+=klist("dTetine",TETINE); o+=klist("dCou",COU)
    o+=kwhen("dYeux",YEUX); o+=kwhen("dBouche",BOUCHE); o+=kwhen("dCheveuxArriere",CH_AR); o+=kwhen("dCheveuxAvant",CH_AV)
    o+=kwhen("dHaut",HAUT); o+=kwhen("dAccessoire",ACCESSOIRE)
    o+=kwhen("dAnimal",{i:v for i,v in enumerate(ANIMAUX.values())})
    return "\n".join(o)
if __name__=='__main__' and len(sys.argv)>1:
    open(sys.argv[1],'w').write(kotlin())
