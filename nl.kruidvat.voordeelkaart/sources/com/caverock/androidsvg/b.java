package com.caverock.androidsvg;

import android.util.Log;
import com.caverock.androidsvg.g;
import com.caverock.androidsvg.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CSSParser.java */
/* JADX INFO: loaded from: classes3.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f14392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f14393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14394c;

    /* JADX INFO: compiled from: CSSParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14396b;

        static {
            int[] iArr = new int[j.values().length];
            f14396b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14396b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14396b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14396b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14396b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14396b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14396b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14396b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14396b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14396b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14396b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14396b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14396b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14396b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14396b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14396b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14396b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14396b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f14396b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14396b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14396b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14396b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14396b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14396b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f14395a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14395a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14395a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: com.caverock.androidsvg.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CSSParser.java */
    private static class C0234b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f14398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f14399c;

        C0234b(String str, c cVar, String str2) {
            this.f14397a = str;
            this.f14398b = cVar;
            this.f14399c = str2;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class d extends i.C0238i {

        /* JADX INFO: compiled from: CSSParser.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14400a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f14401b;

            a(int i11, int i12) {
                this.f14400a = i11;
                this.f14401b = i12;
            }
        }

        d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        private int C(int i11) {
            if (i11 >= 48 && i11 <= 57) {
                return i11 - 48;
            }
            if (i11 >= 65 && i11 <= 70) {
                return i11 - 55;
            }
            if (i11 < 97 || i11 > 102) {
                return -1;
            }
            return i11 - 87;
        }

        private a D() throws com.caverock.androidsvg.a {
            com.caverock.androidsvg.c cVarC;
            a aVar;
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            if (!f('(')) {
                return null;
            }
            A();
            int i12 = 1;
            if (g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i13 = (!f('+') && f('-')) ? -1 : 1;
                    com.caverock.androidsvg.c cVarC2 = com.caverock.androidsvg.c.c(this.f14703a, this.f14704b, this.f14705c, false);
                    if (cVarC2 != null) {
                        this.f14704b = cVarC2.a();
                    }
                    if (f('n') || f('N')) {
                        if (cVarC2 == null) {
                            cVarC2 = new com.caverock.androidsvg.c(1L, this.f14704b);
                        }
                        A();
                        boolean zF = f('+');
                        if (!zF && (zF = f('-'))) {
                            i12 = -1;
                        }
                        if (zF) {
                            A();
                            cVarC = com.caverock.androidsvg.c.c(this.f14703a, this.f14704b, this.f14705c, false);
                            if (cVarC == null) {
                                this.f14704b = i11;
                                return null;
                            }
                            this.f14704b = cVarC.a();
                            int i14 = i12;
                            i12 = i13;
                            i13 = i14;
                        } else {
                            int i15 = i12;
                            i12 = i13;
                            i13 = i15;
                            cVarC = null;
                        }
                    } else {
                        cVarC = cVarC2;
                        cVarC2 = null;
                    }
                    aVar = new a(cVarC2 == null ? 0 : i12 * cVarC2.d(), cVarC != null ? i13 * cVarC.d() : 0);
                }
            }
            A();
            if (f(')')) {
                return aVar;
            }
            this.f14704b = i11;
            return null;
        }

        private String E() {
            if (h()) {
                return null;
            }
            String strQ = q();
            return strQ != null ? strQ : H();
        }

        private List<String> G() throws com.caverock.androidsvg.a {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            if (!f('(')) {
                return null;
            }
            A();
            ArrayList arrayList = null;
            do {
                String strH = H();
                if (strH == null) {
                    this.f14704b = i11;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strH);
                A();
            } while (z());
            if (f(')')) {
                return arrayList;
            }
            this.f14704b = i11;
            return null;
        }

        private List<s> K() throws com.caverock.androidsvg.a {
            List<t> list;
            List<g> list2;
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            if (!f('(')) {
                return null;
            }
            A();
            List<s> listL = L();
            if (listL == null) {
                this.f14704b = i11;
                return null;
            }
            if (!f(')')) {
                this.f14704b = i11;
                return null;
            }
            Iterator<s> it = listL.iterator();
            while (it.hasNext() && (list = it.next().f14417a) != null) {
                Iterator<t> it2 = list.iterator();
                while (it2.hasNext() && (list2 = it2.next().f14422d) != null) {
                    Iterator<g> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (it3.next() instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return listL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<s> L() throws com.caverock.androidsvg.a {
            a aVar = null;
            if (h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!h() && M(sVar)) {
                if (z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        private void O(s sVar, t tVar) throws com.caverock.androidsvg.a {
            g gVar;
            g hVar;
            g gVar2;
            String strH = H();
            if (strH == null) {
                throw new com.caverock.androidsvg.a("Invalid pseudo class");
            }
            j jVarA = j.a(strH);
            a aVar = null;
            switch (a.f14396b[jVarA.ordinal()]) {
                case 1:
                    g hVar2 = new h(0, 1, true, false, null);
                    sVar.b();
                    gVar2 = hVar2;
                    gVar = gVar2;
                    tVar.b(gVar);
                    return;
                case 2:
                    g hVar3 = new h(0, 1, false, false, null);
                    sVar.b();
                    gVar = hVar3;
                    tVar.b(gVar);
                    return;
                case 3:
                    g mVar = new m(false, null);
                    sVar.b();
                    gVar = mVar;
                    tVar.b(gVar);
                    return;
                case 4:
                    hVar = new h(0, 1, true, true, tVar.f14420b);
                    sVar.b();
                    gVar = hVar;
                    tVar.b(gVar);
                    return;
                case 5:
                    g hVar4 = new h(0, 1, false, true, tVar.f14420b);
                    sVar.b();
                    gVar = hVar4;
                    tVar.b(gVar);
                    return;
                case 6:
                    g mVar2 = new m(true, tVar.f14420b);
                    sVar.b();
                    gVar = mVar2;
                    tVar.b(gVar);
                    return;
                case 7:
                    g nVar = new n(aVar);
                    sVar.b();
                    gVar = nVar;
                    tVar.b(gVar);
                    return;
                case 8:
                    g iVar = new i(aVar);
                    sVar.b();
                    gVar = iVar;
                    tVar.b(gVar);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z11 = jVarA == j.nth_child || jVarA == j.nth_of_type;
                    boolean z12 = jVarA == j.nth_of_type || jVarA == j.nth_last_of_type;
                    a aVarD = D();
                    if (aVarD == null) {
                        throw new com.caverock.androidsvg.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    hVar = new h(aVarD.f14400a, aVarD.f14401b, z11, z12, tVar.f14420b);
                    sVar.b();
                    gVar = hVar;
                    tVar.b(gVar);
                    return;
                case 13:
                    List<s> listK = K();
                    if (listK == null) {
                        throw new com.caverock.androidsvg.a("Invalid or missing parameter section for pseudo class: " + strH);
                    }
                    k kVar = new k(listK);
                    sVar.f14418b = kVar.b();
                    gVar2 = kVar;
                    gVar = gVar2;
                    tVar.b(gVar);
                    return;
                case 14:
                    g oVar = new o(aVar);
                    sVar.b();
                    gVar = oVar;
                    tVar.b(gVar);
                    return;
                case 15:
                    G();
                    g lVar = new l(strH);
                    sVar.b();
                    gVar = lVar;
                    tVar.b(gVar);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    g lVar2 = new l(strH);
                    sVar.b();
                    gVar = lVar2;
                    tVar.b(gVar);
                    return;
                default:
                    throw new com.caverock.androidsvg.a("Unsupported pseudo class: " + strH);
            }
        }

        private int P() {
            int i11;
            if (h()) {
                return this.f14704b;
            }
            int i12 = this.f14704b;
            int iCharAt = this.f14703a.charAt(i12);
            if (iCharAt == 45) {
                iCharAt = a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i11 = i12;
            } else {
                int iA = a();
                while (true) {
                    if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                        break;
                    }
                    iA = a();
                }
                i11 = this.f14704b;
            }
            this.f14704b = i12;
            return i11;
        }

        String F() {
            int iC;
            if (h()) {
                return null;
            }
            char cCharAt = this.f14703a.charAt(this.f14704b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f14704b++;
            int iIntValue = l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = l().intValue();
                        } else {
                            int iC2 = C(iIntValue);
                            if (iC2 != -1) {
                                for (int i11 = 1; i11 <= 5 && (iC = C((iIntValue = l().intValue()))) != -1; i11++) {
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = l().intValue();
            }
            return sb2.toString();
        }

        String H() {
            int iP = P();
            int i11 = this.f14704b;
            if (iP == i11) {
                return null;
            }
            String strSubstring = this.f14703a.substring(i11, iP);
            this.f14704b = iP;
            return strSubstring;
        }

        String I() {
            char cCharAt;
            int iC;
            StringBuilder sb2 = new StringBuilder();
            while (!h() && (cCharAt = this.f14703a.charAt(this.f14704b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f14704b++;
                if (cCharAt == '\\') {
                    if (!h()) {
                        String str = this.f14703a;
                        int i11 = this.f14704b;
                        this.f14704b = i11 + 1;
                        cCharAt = str.charAt(i11);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iC2 = C(cCharAt);
                            if (iC2 != -1) {
                                for (int i12 = 1; i12 <= 5 && !h() && (iC = C(this.f14703a.charAt(this.f14704b))) != -1; i12++) {
                                    this.f14704b++;
                                    iC2 = (iC2 * 16) + iC;
                                }
                                sb2.append((char) iC2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        String J() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            int iCharAt = this.f14703a.charAt(i11);
            int i12 = i11;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !j(iCharAt)) {
                if (!k(iCharAt)) {
                    i12 = this.f14704b + 1;
                }
                iCharAt = a();
            }
            if (this.f14704b > i11) {
                return this.f14703a.substring(i11, i12);
            }
            this.f14704b = i11;
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean M(com.caverock.androidsvg.b.s r11) throws com.caverock.androidsvg.a {
            /*
                Method dump skipped, instruction units count: 310
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.b.d.M(com.caverock.androidsvg.b$s):boolean");
        }

        String N() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            if (!g("url(")) {
                return null;
            }
            A();
            String strF = F();
            if (strF == null) {
                strF = I();
            }
            if (strF == null) {
                this.f14704b = i11;
                return null;
            }
            A();
            if (h() || g(")")) {
                return strF;
            }
            this.f14704b = i11;
            return null;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* JADX INFO: compiled from: CSSParser.java */
    enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private interface g {
        boolean a(q qVar, g.l0 l0Var);
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14405c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f14406d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f14407e;

        h(int i11, int i12, boolean z11, boolean z12, String str) {
            this.f14403a = i11;
            this.f14404b = i12;
            this.f14405c = z11;
            this.f14406d = z12;
            this.f14407e = str;
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            int i11;
            int i12;
            String strO = (this.f14406d && this.f14407e == null) ? l0Var.o() : this.f14407e;
            g.j0 j0Var = l0Var.f14557b;
            if (j0Var != null) {
                Iterator<g.n0> it = j0Var.f().iterator();
                i11 = 0;
                i12 = 0;
                while (it.hasNext()) {
                    g.l0 l0Var2 = (g.l0) it.next();
                    if (l0Var2 == l0Var) {
                        i11 = i12;
                    }
                    if (strO == null || l0Var2.o().equals(strO)) {
                        i12++;
                    }
                }
            } else {
                i11 = 0;
                i12 = 1;
            }
            int i13 = this.f14405c ? i11 + 1 : i12 - i11;
            int i14 = this.f14403a;
            if (i14 == 0) {
                return i13 == this.f14404b;
            }
            int i15 = this.f14404b;
            return (i13 - i15) % i14 == 0 && (Integer.signum(i13 - i15) == 0 || Integer.signum(i13 - this.f14404b) == Integer.signum(this.f14403a));
        }

        public String toString() {
            String str = this.f14405c ? "" : "last-";
            return this.f14406d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f14403a), Integer.valueOf(this.f14404b), this.f14407e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f14403a), Integer.valueOf(this.f14404b));
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class i implements g {
        private i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return !(l0Var instanceof g.j0) || ((g.j0) l0Var).f().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;

        private static final Map<String, j> cache = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    cache.put(jVar.name().replace('_', '-'), jVar);
                }
            }
        }

        public static j a(String str) {
            j jVar = cache.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class k implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<s> f14408a;

        k(List<s> list) {
            this.f14408a = list;
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            Iterator<s> it = this.f14408a.iterator();
            while (it.hasNext()) {
                if (b.l(qVar, it.next(), l0Var)) {
                    return false;
                }
            }
            return true;
        }

        int b() {
            Iterator<s> it = this.f14408a.iterator();
            int i11 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i12 = it.next().f14418b;
                if (i12 > i11) {
                    i11 = i12;
                }
            }
            return i11;
        }

        public String toString() {
            return "not(" + this.f14408a + ")";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class l implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14409a;

        l(String str) {
            this.f14409a = str;
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return false;
        }

        public String toString() {
            return this.f14409a;
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class m implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14411b;

        public m(boolean z11, String str) {
            this.f14410a = z11;
            this.f14411b = str;
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            int i11;
            String strO = (this.f14410a && this.f14411b == null) ? l0Var.o() : this.f14411b;
            g.j0 j0Var = l0Var.f14557b;
            if (j0Var != null) {
                Iterator<g.n0> it = j0Var.f().iterator();
                i11 = 0;
                while (it.hasNext()) {
                    g.l0 l0Var2 = (g.l0) it.next();
                    if (strO == null || l0Var2.o().equals(strO)) {
                        i11++;
                    }
                }
            } else {
                i11 = 1;
            }
            return i11 == 1;
        }

        public String toString() {
            return this.f14410a ? String.format("only-of-type <%s>", this.f14411b) : String.format("only-child", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class n implements g {
        private n() {
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return l0Var.f14557b == null;
        }

        public String toString() {
            return "root";
        }

        /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class o implements g {
        private o() {
        }

        @Override // com.caverock.androidsvg.b.g
        public boolean a(q qVar, g.l0 l0Var) {
            return qVar != null && l0Var == qVar.f14415a;
        }

        public String toString() {
            return "target";
        }

        /* synthetic */ o(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s f14412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g.e0 f14413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        u f14414c;

        p(s sVar, g.e0 e0Var, u uVar) {
            this.f14412a = sVar;
            this.f14413b = e0Var;
            this.f14414c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f14412a) + " {...} (src=" + this.f14414c + ")";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g.l0 f14415a;

        q() {
        }

        public String toString() {
            g.l0 l0Var = this.f14415a;
            return l0Var != null ? String.format("<%s id=\"%s\">", l0Var.o(), this.f14415a.f14546c) : "";
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    static class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<p> f14416a = null;

        r() {
        }

        void a(p pVar) {
            if (this.f14416a == null) {
                this.f14416a = new ArrayList();
            }
            for (int i11 = 0; i11 < this.f14416a.size(); i11++) {
                if (this.f14416a.get(i11).f14412a.f14418b > pVar.f14412a.f14418b) {
                    this.f14416a.add(i11, pVar);
                    return;
                }
            }
            this.f14416a.add(pVar);
        }

        void b(r rVar) {
            if (rVar.f14416a == null) {
                return;
            }
            if (this.f14416a == null) {
                this.f14416a = new ArrayList(rVar.f14416a.size());
            }
            Iterator<p> it = rVar.f14416a.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        List<p> c() {
            return this.f14416a;
        }

        boolean d() {
            List<p> list = this.f14416a;
            return list == null || list.isEmpty();
        }

        void e(u uVar) {
            List<p> list = this.f14416a;
            if (list == null) {
                return;
            }
            Iterator<p> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f14414c == uVar) {
                    it.remove();
                }
            }
        }

        int f() {
            List<p> list = this.f14416a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f14416a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<p> it = this.f14416a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    private static class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f14419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f14420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<C0234b> f14421c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<g> f14422d = null;

        t(e eVar, String str) {
            this.f14419a = null;
            this.f14420b = null;
            this.f14419a = eVar == null ? e.DESCENDANT : eVar;
            this.f14420b = str;
        }

        void a(String str, c cVar, String str2) {
            if (this.f14421c == null) {
                this.f14421c = new ArrayList();
            }
            this.f14421c.add(new C0234b(str, cVar, str2));
        }

        void b(g gVar) {
            if (this.f14422d == null) {
                this.f14422d = new ArrayList();
            }
            this.f14422d.add(gVar);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            e eVar = this.f14419a;
            if (eVar == e.CHILD) {
                sb2.append("> ");
            } else if (eVar == e.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f14420b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<C0234b> list = this.f14421c;
            if (list != null) {
                for (C0234b c0234b : list) {
                    sb2.append('[');
                    sb2.append(c0234b.f14397a);
                    int i11 = a.f14395a[c0234b.f14398b.ordinal()];
                    if (i11 == 1) {
                        sb2.append('=');
                        sb2.append(c0234b.f14399c);
                    } else if (i11 == 2) {
                        sb2.append("~=");
                        sb2.append(c0234b.f14399c);
                    } else if (i11 == 3) {
                        sb2.append("|=");
                        sb2.append(c0234b.f14399c);
                    }
                    sb2.append(']');
                }
            }
            List<g> list2 = this.f14422d;
            if (list2 != null) {
                for (g gVar : list2) {
                    sb2.append(':');
                    sb2.append(gVar);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: CSSParser.java */
    enum u {
        Document,
        RenderOptions
    }

    b(u uVar) {
        this(f.screen, uVar);
    }

    private static int a(List<g.j0> list, int i11, g.l0 l0Var) {
        int i12 = 0;
        if (i11 < 0) {
            return 0;
        }
        g.j0 j0Var = list.get(i11);
        g.j0 j0Var2 = l0Var.f14557b;
        if (j0Var != j0Var2) {
            return -1;
        }
        Iterator<g.n0> it = j0Var2.f().iterator();
        while (it.hasNext()) {
            if (it.next() == l0Var) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    static boolean b(String str, f fVar) {
        d dVar = new d(str);
        dVar.A();
        return c(h(dVar), fVar);
    }

    private static boolean c(List<f> list, f fVar) {
        for (f fVar2 : list) {
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    private void e(r rVar, d dVar) throws com.caverock.androidsvg.a {
        String strH = dVar.H();
        dVar.A();
        if (strH == null) {
            throw new com.caverock.androidsvg.a("Invalid '@' rule");
        }
        if (!this.f14394c && strH.equals("media")) {
            List<f> listH = h(dVar);
            if (!dVar.f('{')) {
                throw new com.caverock.androidsvg.a("Invalid @media rule: missing rule set");
            }
            dVar.A();
            if (c(listH, this.f14392a)) {
                this.f14394c = true;
                rVar.b(j(dVar));
                this.f14394c = false;
            } else {
                j(dVar);
            }
            if (!dVar.h() && !dVar.f('}')) {
                throw new com.caverock.androidsvg.a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f14394c || !strH.equals("import")) {
            p("Ignoring @%s rule", strH);
            o(dVar);
        } else {
            String strN = dVar.N();
            if (strN == null) {
                strN = dVar.F();
            }
            if (strN == null) {
                throw new com.caverock.androidsvg.a("Invalid @import rule: expected string or url()");
            }
            dVar.A();
            h(dVar);
            if (!dVar.h() && !dVar.f(';')) {
                throw new com.caverock.androidsvg.a("Invalid @media rule: expected '}' at end of rule set");
            }
            com.caverock.androidsvg.g.k();
        }
        dVar.A();
    }

    public static List<String> f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.h()) {
            String strR = dVar.r();
            if (strR != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strR);
                dVar.A();
            }
        }
        return arrayList;
    }

    private g.e0 g(d dVar) throws com.caverock.androidsvg.a {
        g.e0 e0Var = new g.e0();
        do {
            String strH = dVar.H();
            dVar.A();
            if (!dVar.f(':')) {
                throw new com.caverock.androidsvg.a("Expected ':'");
            }
            dVar.A();
            String strJ = dVar.J();
            if (strJ == null) {
                throw new com.caverock.androidsvg.a("Expected property value");
            }
            dVar.A();
            if (dVar.f('!')) {
                dVar.A();
                if (!dVar.g("important")) {
                    throw new com.caverock.androidsvg.a("Malformed rule set: found unexpected '!'");
                }
                dVar.A();
            }
            dVar.f(';');
            com.caverock.androidsvg.i.S0(e0Var, strH, strJ);
            dVar.A();
            if (dVar.h()) {
                break;
            }
        } while (!dVar.f('}'));
        return e0Var;
    }

    private static List<f> h(d dVar) {
        String strW;
        ArrayList arrayList = new ArrayList();
        while (!dVar.h() && (strW = dVar.w()) != null) {
            try {
                arrayList.add(f.valueOf(strW));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.z()) {
                break;
            }
        }
        return arrayList;
    }

    private boolean i(r rVar, d dVar) throws com.caverock.androidsvg.a {
        List listL = dVar.L();
        if (listL == null || listL.isEmpty()) {
            return false;
        }
        if (!dVar.f('{')) {
            throw new com.caverock.androidsvg.a("Malformed rule block: expected '{'");
        }
        dVar.A();
        g.e0 e0VarG = g(dVar);
        dVar.A();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            rVar.a(new p((s) it.next(), e0VarG, this.f14393b));
        }
        return true;
    }

    private r j(d dVar) {
        r rVar = new r();
        while (!dVar.h()) {
            try {
                if (!dVar.g("<!--") && !dVar.g("-->")) {
                    if (!dVar.f('@')) {
                        if (!i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        e(rVar, dVar);
                    }
                }
            } catch (com.caverock.androidsvg.a e11) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e11.getMessage());
                return rVar;
            }
        }
        return rVar;
    }

    private static boolean k(q qVar, s sVar, int i11, List<g.j0> list, int i12, g.l0 l0Var) {
        t tVarE = sVar.e(i11);
        if (!n(qVar, tVarE, list, i12, l0Var)) {
            return false;
        }
        e eVar = tVarE.f14419a;
        if (eVar == e.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 >= 0) {
                if (m(qVar, sVar, i11 - 1, list, i12)) {
                    return true;
                }
                i12--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i11 - 1, list, i12);
        }
        int iA = a(list, i12, l0Var);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i11 - 1, list, i12, (g.l0) l0Var.f14557b.f().get(iA - 1));
    }

    static boolean l(q qVar, s sVar, g.l0 l0Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l0Var.f14557b; obj != null; obj = ((g.n0) obj).f14557b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.g() == 1 ? n(qVar, sVar.e(0), arrayList, size, l0Var) : k(qVar, sVar, sVar.g() - 1, arrayList, size, l0Var);
    }

    private static boolean m(q qVar, s sVar, int i11, List<g.j0> list, int i12) {
        t tVarE = sVar.e(i11);
        g.l0 l0Var = (g.l0) list.get(i12);
        if (!n(qVar, tVarE, list, i12, l0Var)) {
            return false;
        }
        e eVar = tVarE.f14419a;
        if (eVar == e.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 > 0) {
                i12--;
                if (m(qVar, sVar, i11 - 1, list, i12)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m(qVar, sVar, i11 - 1, list, i12 - 1);
        }
        int iA = a(list, i12, l0Var);
        if (iA <= 0) {
            return false;
        }
        return k(qVar, sVar, i11 - 1, list, i12, (g.l0) l0Var.f14557b.f().get(iA - 1));
    }

    private static boolean n(q qVar, t tVar, List<g.j0> list, int i11, g.l0 l0Var) {
        List<String> list2;
        String str = tVar.f14420b;
        if (str != null && !str.equals(l0Var.o().toLowerCase(Locale.US))) {
            return false;
        }
        List<C0234b> list3 = tVar.f14421c;
        if (list3 != null) {
            for (C0234b c0234b : list3) {
                String str2 = c0234b.f14397a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!c0234b.f14399c.equals(l0Var.f14546c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l0Var.f14550g) == null || !list2.contains(c0234b.f14399c)) {
                    return false;
                }
            }
        }
        List<g> list4 = tVar.f14422d;
        if (list4 == null) {
            return true;
        }
        Iterator<g> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().a(qVar, l0Var)) {
                return false;
            }
        }
        return true;
    }

    private void o(d dVar) {
        int i11 = 0;
        while (!dVar.h()) {
            int iIntValue = dVar.l().intValue();
            if (iIntValue == 59 && i11 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i11++;
            } else if (iIntValue == 125 && i11 > 0 && i11 - 1 == 0) {
                return;
            }
        }
    }

    private static void p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    r d(String str) {
        d dVar = new d(str);
        dVar.A();
        return j(dVar);
    }

    b(f fVar, u uVar) {
        this.f14394c = false;
        this.f14392a = fVar;
        this.f14393b = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CSSParser.java */
    static class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<t> f14417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14418b;

        private s() {
            this.f14417a = null;
            this.f14418b = 0;
        }

        void a(t tVar) {
            if (this.f14417a == null) {
                this.f14417a = new ArrayList();
            }
            this.f14417a.add(tVar);
        }

        void b() {
            this.f14418b += 1000;
        }

        void c() {
            this.f14418b++;
        }

        void d() {
            this.f14418b += 1000000;
        }

        t e(int i11) {
            return this.f14417a.get(i11);
        }

        boolean f() {
            List<t> list = this.f14417a;
            return list == null || list.isEmpty();
        }

        int g() {
            List<t> list = this.f14417a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<t> it = this.f14417a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.f14418b);
            sb2.append(']');
            return sb2.toString();
        }

        /* synthetic */ s(a aVar) {
            this();
        }
    }
}
