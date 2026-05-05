package no;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.m;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import qo.p;

/* JADX INFO: compiled from: ReaderBasedJsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends jo.b {

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private static final int f54975n2 = g.a.ALLOW_TRAILING_COMMA.d();

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private static final int f54976o2 = g.a.ALLOW_NUMERIC_LEADING_ZEROS.d();

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f54977p2 = g.a.ALLOW_NON_NUMERIC_NUMBERS.d();

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private static final int f54978q2 = g.a.ALLOW_MISSING_VALUES.d();

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private static final int f54979r2 = g.a.ALLOW_SINGLE_QUOTES.d();

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private static final int f54980s2 = g.a.ALLOW_UNQUOTED_FIELD_NAMES.d();

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private static final int f54981t2 = g.a.ALLOW_COMMENTS.d();

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private static final int f54982u2 = g.a.ALLOW_YAML_COMMENTS.d();

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    protected static final int[] f54983v2 = ko.c.g();

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    protected Reader f54984d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    protected char[] f54985e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    protected boolean f54986f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    protected j f54987g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    protected final oo.b f54988h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    protected final int f54989i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    protected boolean f54990j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    protected long f54991k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    protected int f54992l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    protected int f54993m2;

    public f(ko.f fVar, int i11, Reader reader, j jVar, oo.b bVar, char[] cArr, int i12, int i13, boolean z11) {
        super(fVar, i11);
        this.f54984d2 = reader;
        this.f54987g2 = jVar;
        this.f54985e2 = cArr;
        this.f42433r = i12;
        this.f42435x = i13;
        this.B = i12;
        this.f42437y = -i12;
        this.f54988h2 = bVar;
        this.f54989i2 = bVar.m();
        this.f54986f2 = z11;
    }

    private final int A4() throws IOException {
        if (this.f42433r >= this.f42435x && !X3()) {
            return f3();
        }
        char[] cArr = this.f54985e2;
        int i11 = this.f42433r;
        int i12 = i11 + 1;
        this.f42433r = i12;
        char c11 = cArr[i11];
        if (c11 > ' ') {
            if (c11 != '/' && c11 != '#') {
                return c11;
            }
            this.f42433r = i11;
            return B4();
        }
        if (c11 != ' ') {
            if (c11 == '\n') {
                this.A++;
                this.B = i12;
            } else if (c11 == '\r') {
                t4();
            } else if (c11 != '\t') {
                Q2(c11);
            }
        }
        while (true) {
            int i13 = this.f42433r;
            if (i13 >= this.f42435x) {
                return B4();
            }
            char[] cArr2 = this.f54985e2;
            int i14 = i13 + 1;
            this.f42433r = i14;
            char c12 = cArr2[i13];
            if (c12 > ' ') {
                if (c12 != '/' && c12 != '#') {
                    return c12;
                }
                this.f42433r = i13;
                return B4();
            }
            if (c12 != ' ') {
                if (c12 == '\n') {
                    this.A++;
                    this.B = i14;
                } else if (c12 == '\r') {
                    t4();
                } else if (c12 != '\t') {
                    Q2(c12);
                }
            }
        }
    }

    private int B4() throws IOException {
        char c11;
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                return f3();
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            int i12 = i11 + 1;
            this.f42433r = i12;
            c11 = cArr[i11];
            if (c11 > ' ') {
                if (c11 == '/') {
                    x4();
                } else if (c11 != '#' || !C4()) {
                    break;
                }
            } else if (c11 != ' ') {
                if (c11 == '\n') {
                    this.A++;
                    this.B = i12;
                } else if (c11 == '\r') {
                    t4();
                } else if (c11 != '\t') {
                    Q2(c11);
                }
            }
        }
        return c11;
    }

    private boolean C4() throws IOException {
        if ((this.f14825a & f54982u2) == 0) {
            return false;
        }
        y4();
        return true;
    }

    private final void D4() {
        int i11 = this.f42433r;
        this.C = this.f42437y + ((long) i11);
        this.D = this.A;
        this.E = i11 - this.B;
    }

    private final void E4() {
        int i11 = this.f42433r;
        this.f54991k2 = i11;
        this.f54992l2 = this.A;
        this.f54993m2 = i11 - this.B;
    }

    private char F4() throws IOException {
        char c11;
        if ((this.f42433r >= this.f42435x && !X3()) || (c11 = this.f54985e2[this.f42433r]) < '0' || c11 > '9') {
            return '0';
        }
        if ((this.f14825a & f54976o2) == 0) {
            S2("Leading zeroes not allowed");
        }
        this.f42433r++;
        if (c11 != '0') {
            return c11;
        }
        do {
            if (this.f42433r >= this.f42435x && !X3()) {
                return c11;
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            c11 = cArr[i11];
            if (c11 < '0' || c11 > '9') {
                return '0';
            }
            this.f42433r = i11 + 1;
        } while (c11 == '0');
        return c11;
    }

    private final char G4() throws IOException {
        char c11;
        int i11 = this.f42433r;
        if (i11 >= this.f42435x || ((c11 = this.f54985e2[i11]) >= '0' && c11 <= '9')) {
            return F4();
        }
        return '0';
    }

    private final void H4(int i11) throws IOException {
        int i12 = this.f42433r;
        int i13 = i12 + 1;
        this.f42433r = i13;
        if (i11 != 9) {
            if (i11 == 10) {
                this.A++;
                this.B = i13;
            } else if (i11 == 13) {
                this.f42433r = i12;
            } else if (i11 != 32) {
                M2(i11);
            }
        }
    }

    private final void L3(String str, int i11, int i12) throws IOException {
        if (Character.isJavaIdentifierPart((char) i12)) {
            p4(str.substring(0, i11));
        }
    }

    private void M3(int i11) throws JsonParseException {
        if (i11 == 93) {
            D4();
            if (!this.F.g()) {
                s3(i11, '}');
            }
            this.F = this.F.m();
            this.f42449c = i.END_ARRAY;
        }
        if (i11 == 125) {
            D4();
            if (!this.F.h()) {
                s3(i11, ']');
            }
            this.F = this.F.m();
            this.f42449c = i.END_OBJECT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String V3(int r5, int r6, int[] r7) throws java.io.IOException {
        /*
            r4 = this;
            qo.p r0 = r4.L
            char[] r1 = r4.f54985e2
            int r2 = r4.f42433r
            int r2 = r2 - r5
            r0.v(r1, r5, r2)
            qo.p r5 = r4.L
            char[] r5 = r5.p()
            qo.p r0 = r4.L
            int r0 = r0.q()
            int r1 = r7.length
        L17:
            int r2 = r4.f42433r
            int r3 = r4.f42435x
            if (r2 < r3) goto L24
            boolean r2 = r4.X3()
            if (r2 != 0) goto L24
            goto L37
        L24:
            char[] r2 = r4.f54985e2
            int r3 = r4.f42433r
            char r2 = r2[r3]
            if (r2 >= r1) goto L31
            r3 = r7[r2]
            if (r3 == 0) goto L51
            goto L37
        L31:
            boolean r3 = java.lang.Character.isJavaIdentifierPart(r2)
            if (r3 != 0) goto L51
        L37:
            qo.p r5 = r4.L
            r5.y(r0)
            qo.p r5 = r4.L
            char[] r7 = r5.r()
            int r0 = r5.s()
            int r5 = r5.z()
            oo.b r1 = r4.f54988h2
            java.lang.String r5 = r1.l(r7, r0, r5, r6)
            return r5
        L51:
            int r3 = r4.f42433r
            int r3 = r3 + 1
            r4.f42433r = r3
            int r6 = r6 * 33
            int r6 = r6 + r2
            int r3 = r0 + 1
            r5[r0] = r2
            int r0 = r5.length
            if (r3 < r0) goto L69
            qo.p r5 = r4.L
            char[] r5 = r5.n()
            r0 = 0
            goto L17
        L69:
            r0 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: no.f.V3(int, int, int[]):java.lang.String");
    }

    private final void Z3() throws IOException {
        int i11;
        char c11;
        int i12 = this.f42433r;
        if (i12 + 4 < this.f42435x) {
            char[] cArr = this.f54985e2;
            if (cArr[i12] == 'a' && cArr[i12 + 1] == 'l' && cArr[i12 + 2] == 's' && cArr[i12 + 3] == 'e' && ((c11 = cArr[(i11 = i12 + 4)]) < '0' || c11 == ']' || c11 == '}')) {
                this.f42433r = i11;
                return;
            }
        }
        b4("false", 1);
    }

    private final void a4() throws IOException {
        int i11;
        char c11;
        int i12 = this.f42433r;
        if (i12 + 3 < this.f42435x) {
            char[] cArr = this.f54985e2;
            if (cArr[i12] == 'u' && cArr[i12 + 1] == 'l' && cArr[i12 + 2] == 'l' && ((c11 = cArr[(i11 = i12 + 3)]) < '0' || c11 == ']' || c11 == '}')) {
                this.f42433r = i11;
                return;
            }
        }
        b4(Address.ADDRESS_NULL_PLACEHOLDER, 1);
    }

    private final void c4(String str, int i11) throws IOException {
        int i12;
        char c11;
        int length = str.length();
        do {
            if ((this.f42433r >= this.f42435x && !X3()) || this.f54985e2[this.f42433r] != str.charAt(i11)) {
                p4(str.substring(0, i11));
            }
            i12 = this.f42433r + 1;
            this.f42433r = i12;
            i11++;
        } while (i11 < length);
        if ((i12 < this.f42435x || X3()) && (c11 = this.f54985e2[this.f42433r]) >= '0' && c11 != ']' && c11 != '}') {
            L3(str, i11, c11);
        }
    }

    private final void d4() throws IOException {
        int i11;
        char c11;
        int i12 = this.f42433r;
        if (i12 + 3 < this.f42435x) {
            char[] cArr = this.f54985e2;
            if (cArr[i12] == 'r' && cArr[i12 + 1] == 'u' && cArr[i12 + 2] == 'e' && ((c11 = cArr[(i11 = i12 + 3)]) < '0' || c11 == ']' || c11 == '}')) {
                this.f42433r = i11;
                return;
            }
        }
        b4("true", 1);
    }

    private final i e4() throws IOException {
        this.N = false;
        i iVar = this.H;
        this.H = null;
        if (iVar == i.START_ARRAY) {
            D3(this.D, this.E);
        } else if (iVar == i.START_OBJECT) {
            E3(this.D, this.E);
        }
        this.f42449c = iVar;
        return iVar;
    }

    private final i f4(int i11) throws IOException {
        if (i11 == 34) {
            this.f54990j2 = true;
            i iVar = i.VALUE_STRING;
            this.f42449c = iVar;
            return iVar;
        }
        if (i11 == 91) {
            D3(this.D, this.E);
            i iVar2 = i.START_ARRAY;
            this.f42449c = iVar2;
            return iVar2;
        }
        if (i11 == 102) {
            b4("false", 1);
            i iVar3 = i.VALUE_FALSE;
            this.f42449c = iVar3;
            return iVar3;
        }
        if (i11 == 110) {
            b4(Address.ADDRESS_NULL_PLACEHOLDER, 1);
            i iVar4 = i.VALUE_NULL;
            this.f42449c = iVar4;
            return iVar4;
        }
        if (i11 == 116) {
            b4("true", 1);
            i iVar5 = i.VALUE_TRUE;
            this.f42449c = iVar5;
            return iVar5;
        }
        if (i11 == 123) {
            E3(this.D, this.E);
            i iVar6 = i.START_OBJECT;
            this.f42449c = iVar6;
            return iVar6;
        }
        switch (i11) {
            case 44:
                if (!this.F.i() && (this.f14825a & f54978q2) != 0) {
                    this.f42433r--;
                    i iVar7 = i.VALUE_NULL;
                    this.f42449c = iVar7;
                    return iVar7;
                }
                break;
            case 45:
                i iVarM4 = m4(true);
                this.f42449c = iVarM4;
                return iVarM4;
            case 46:
                i iVarI4 = i4(false);
                this.f42449c = iVarI4;
                return iVarI4;
            default:
                switch (i11) {
                    case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    case 49:
                    case 50:
                    case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    case R.styleable.AppCompatTheme_colorError /* 56 */:
                    case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                        i iVarN4 = n4(i11);
                        this.f42449c = iVarN4;
                        return iVarN4;
                }
        }
        i iVarW3 = W3(i11);
        this.f42449c = iVarW3;
        return iVarW3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final com.fasterxml.jackson.core.i h4(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v18 ??, r10v12 ??, r10v6 ??, r10v5 ??, r10v3 ??, r10v10 ??, r10v9 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    private String k4(int i11, int i12, int i13) throws IOException {
        this.L.v(this.f54985e2, i11, this.f42433r - i11);
        char[] cArrP = this.L.p();
        int iQ = this.L.q();
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                K2(" in field name", i.FIELD_NAME);
            }
            char[] cArr = this.f54985e2;
            int i14 = this.f42433r;
            this.f42433r = i14 + 1;
            char cE3 = cArr[i14];
            if (cE3 <= '\\') {
                if (cE3 == '\\') {
                    cE3 = e3();
                } else if (cE3 <= i13) {
                    if (cE3 == i13) {
                        this.L.y(iQ);
                        p pVar = this.L;
                        return this.f54988h2.l(pVar.r(), pVar.s(), pVar.z(), i12);
                    }
                    if (cE3 < ' ') {
                        u3(cE3, "name");
                    }
                }
            }
            i12 = (i12 * 33) + cE3;
            int i15 = iQ + 1;
            cArrP[iQ] = cE3;
            if (i15 >= cArrP.length) {
                cArrP = this.L.n();
                iQ = 0;
            } else {
                iQ = i15;
            }
        }
    }

    private final i l4(boolean z11, int i11) throws IOException {
        int i12;
        char cI4;
        boolean z12;
        int i13;
        char cI42;
        if (z11) {
            i11++;
        }
        this.f42433r = i11;
        char[] cArrL = this.L.l();
        if (z11) {
            cArrL[0] = '-';
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i14 = this.f42433r;
        if (i14 < this.f42435x) {
            char[] cArr = this.f54985e2;
            this.f42433r = i14 + 1;
            cI4 = cArr[i14];
        } else {
            cI4 = I4("No digit following minus sign", i.VALUE_NUMBER_INT);
        }
        if (cI4 == '0') {
            cI4 = G4();
        }
        int i15 = 0;
        while (cI4 >= '0' && cI4 <= '9') {
            i15++;
            if (i12 >= cArrL.length) {
                cArrL = this.L.n();
                i12 = 0;
            }
            int i16 = i12 + 1;
            cArrL[i12] = cI4;
            if (this.f42433r >= this.f42435x && !X3()) {
                cI4 = 0;
                i12 = i16;
                z12 = true;
                break;
            }
            char[] cArr2 = this.f54985e2;
            int i17 = this.f42433r;
            this.f42433r = i17 + 1;
            cI4 = cArr2[i17];
            i12 = i16;
        }
        z12 = false;
        if (i15 == 0 && !h2(d.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.h())) {
            return S3(cI4, z11);
        }
        int i18 = -1;
        if (cI4 == '.') {
            if (i12 >= cArrL.length) {
                cArrL = this.L.n();
                i12 = 0;
            }
            cArrL[i12] = cI4;
            i12++;
            i13 = 0;
            while (true) {
                if (this.f42433r >= this.f42435x && !X3()) {
                    z12 = true;
                    break;
                }
                char[] cArr3 = this.f54985e2;
                int i19 = this.f42433r;
                this.f42433r = i19 + 1;
                cI4 = cArr3[i19];
                if (cI4 < '0' || cI4 > '9') {
                    break;
                }
                i13++;
                if (i12 >= cArrL.length) {
                    cArrL = this.L.n();
                    i12 = 0;
                }
                cArrL[i12] = cI4;
                i12++;
            }
            if (i13 == 0 && !h2(d.ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS.h())) {
                O2(cI4, "Decimal point not followed by a digit");
            }
        } else {
            i13 = -1;
        }
        if (cI4 == 'e' || cI4 == 'E') {
            if (i12 >= cArrL.length) {
                cArrL = this.L.n();
                i12 = 0;
            }
            int i21 = i12 + 1;
            cArrL[i12] = cI4;
            int i22 = this.f42433r;
            if (i22 < this.f42435x) {
                char[] cArr4 = this.f54985e2;
                this.f42433r = i22 + 1;
                cI42 = cArr4[i22];
            } else {
                cI42 = I4("expected a digit for number exponent", i.VALUE_NUMBER_FLOAT);
            }
            if (cI42 == '-' || cI42 == '+') {
                if (i21 >= cArrL.length) {
                    cArrL = this.L.n();
                    i21 = 0;
                }
                int i23 = i21 + 1;
                cArrL[i21] = cI42;
                int i24 = this.f42433r;
                if (i24 < this.f42435x) {
                    char[] cArr5 = this.f54985e2;
                    this.f42433r = i24 + 1;
                    cI42 = cArr5[i24];
                } else {
                    cI42 = I4("expected a digit for number exponent", i.VALUE_NUMBER_FLOAT);
                }
                i21 = i23;
            }
            int i25 = 0;
            cI4 = cI42;
            while (cI4 <= '9' && cI4 >= '0') {
                i25++;
                if (i21 >= cArrL.length) {
                    cArrL = this.L.n();
                    i21 = 0;
                }
                i12 = i21 + 1;
                cArrL[i21] = cI4;
                if (this.f42433r >= this.f42435x && !X3()) {
                    z12 = true;
                    break;
                }
                char[] cArr6 = this.f54985e2;
                int i26 = this.f42433r;
                this.f42433r = i26 + 1;
                cI4 = cArr6[i26];
                i21 = i12;
            }
            i12 = i21;
            i18 = i25;
            if (i18 == 0) {
                O2(cI4, "Exponent indicator not followed by a digit");
            }
        }
        if (!z12) {
            this.f42433r--;
            if (this.F.i()) {
                H4(cI4);
            }
        }
        this.L.y(i12);
        return (i13 >= 0 || i18 >= 0) ? J3(z11, i15, i13, i18) : K3(z11, i15);
    }

    private final i m4(boolean z11) throws IOException {
        int i11 = this.f42433r;
        int i12 = z11 ? i11 - 1 : i11;
        int i13 = this.f42435x;
        if (i11 >= i13) {
            return l4(z11, i12);
        }
        int i14 = i11 + 1;
        char c11 = this.f54985e2[i11];
        char c12 = '9';
        int i15 = 1;
        if (c11 > '9' || c11 < '0') {
            this.f42433r = i14;
            return c11 == '.' ? i4(z11) : T3(c11, z11, true);
        }
        if (c11 == '0') {
            return l4(z11, i12);
        }
        while (i14 < i13) {
            char c13 = c12;
            int i16 = i14 + 1;
            char c14 = this.f54985e2[i14];
            if (c14 < '0' || c14 > c13) {
                if (c14 == '.' || c14 == 'e' || c14 == 'E') {
                    this.f42433r = i16;
                    return h4(c14, i12, i16, z11, i15);
                }
                this.f42433r = i14;
                if (this.F.i()) {
                    H4(c14);
                }
                this.L.v(this.f54985e2, i12, i14 - i12);
                return K3(z11, i15);
            }
            i15++;
            i14 = i16;
            c12 = c13;
        }
        return l4(z11, i12);
    }

    private final int r4() throws IOException {
        char c11;
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                throw e("Unexpected end-of-input within/between " + this.F.k() + " entries");
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            int i12 = i11 + 1;
            this.f42433r = i12;
            c11 = cArr[i11];
            if (c11 > ' ') {
                if (c11 == '/') {
                    x4();
                } else if (c11 != '#' || !C4()) {
                    break;
                }
            } else if (c11 < ' ') {
                if (c11 == '\n') {
                    this.A++;
                    this.B = i12;
                } else if (c11 == '\r') {
                    t4();
                } else if (c11 != '\t') {
                    Q2(c11);
                }
            }
        }
        return c11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        K2(" in a comment", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void s4() throws java.io.IOException {
        /*
            r3 = this;
        L0:
            int r0 = r3.f42433r
            int r1 = r3.f42435x
            if (r0 < r1) goto Lc
            boolean r0 = r3.X3()
            if (r0 == 0) goto L26
        Lc:
            char[] r0 = r3.f54985e2
            int r1 = r3.f42433r
            int r2 = r1 + 1
            r3.f42433r = r2
            char r0 = r0[r1]
            r1 = 42
            if (r0 > r1) goto L0
            if (r0 != r1) goto L3c
            int r0 = r3.f42435x
            if (r2 < r0) goto L2d
            boolean r0 = r3.X3()
            if (r0 != 0) goto L2d
        L26:
            java.lang.String r0 = " in a comment"
            r1 = 0
            r3.K2(r0, r1)
            return
        L2d:
            char[] r0 = r3.f54985e2
            int r1 = r3.f42433r
            char r0 = r0[r1]
            r2 = 47
            if (r0 != r2) goto L0
            int r1 = r1 + 1
            r3.f42433r = r1
            return
        L3c:
            r1 = 32
            if (r0 >= r1) goto L0
            r1 = 10
            if (r0 != r1) goto L4d
            int r0 = r3.A
            int r0 = r0 + 1
            r3.A = r0
            r3.B = r2
            goto L0
        L4d:
            r1 = 13
            if (r0 != r1) goto L55
            r3.t4()
            goto L0
        L55:
            r1 = 9
            if (r0 == r1) goto L0
            r3.Q2(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: no.f.s4():void");
    }

    private final int u4() throws IOException {
        int i11 = this.f42433r;
        if (i11 + 4 >= this.f42435x) {
            return v4(false);
        }
        char[] cArr = this.f54985e2;
        char c11 = cArr[i11];
        if (c11 == ':') {
            int i12 = i11 + 1;
            this.f42433r = i12;
            char c12 = cArr[i12];
            if (c12 > ' ') {
                if (c12 == '/' || c12 == '#') {
                    return v4(true);
                }
                this.f42433r = i11 + 2;
                return c12;
            }
            if (c12 == ' ' || c12 == '\t') {
                int i13 = i11 + 2;
                this.f42433r = i13;
                char c13 = cArr[i13];
                if (c13 > ' ') {
                    if (c13 == '/' || c13 == '#') {
                        return v4(true);
                    }
                    this.f42433r = i11 + 3;
                    return c13;
                }
            }
            return v4(true);
        }
        if (c11 == ' ' || c11 == '\t') {
            int i14 = i11 + 1;
            this.f42433r = i14;
            c11 = cArr[i14];
        }
        if (c11 != ':') {
            return v4(false);
        }
        int i15 = this.f42433r;
        int i16 = i15 + 1;
        this.f42433r = i16;
        char c14 = cArr[i16];
        if (c14 > ' ') {
            if (c14 == '/' || c14 == '#') {
                return v4(true);
            }
            this.f42433r = i15 + 2;
            return c14;
        }
        if (c14 == ' ' || c14 == '\t') {
            int i17 = i15 + 2;
            this.f42433r = i17;
            char c15 = cArr[i17];
            if (c15 > ' ') {
                if (c15 == '/' || c15 == '#') {
                    return v4(true);
                }
                this.f42433r = i15 + 3;
                return c15;
            }
        }
        return v4(true);
    }

    private final int v4(boolean z11) throws IOException {
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                K2(" within/between " + this.F.k() + " entries", null);
                return -1;
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            int i12 = i11 + 1;
            this.f42433r = i12;
            char c11 = cArr[i11];
            if (c11 > ' ') {
                if (c11 == '/') {
                    x4();
                } else if (c11 != '#' || !C4()) {
                    if (z11) {
                        return c11;
                    }
                    if (c11 != ':') {
                        N2(c11, "was expecting a colon to separate field name and value");
                    }
                    z11 = true;
                }
            } else if (c11 < ' ') {
                if (c11 == '\n') {
                    this.A++;
                    this.B = i12;
                } else if (c11 == '\r') {
                    t4();
                } else if (c11 != '\t') {
                    Q2(c11);
                }
            }
        }
    }

    private final int w4(int i11) throws IOException {
        if (i11 != 44) {
            N2(i11, "was expecting comma to separate " + this.F.k() + " entries");
        }
        while (true) {
            int i12 = this.f42433r;
            if (i12 >= this.f42435x) {
                return r4();
            }
            char[] cArr = this.f54985e2;
            int i13 = i12 + 1;
            this.f42433r = i13;
            char c11 = cArr[i12];
            if (c11 > ' ') {
                if (c11 != '/' && c11 != '#') {
                    return c11;
                }
                this.f42433r = i12;
                return r4();
            }
            if (c11 < ' ') {
                if (c11 == '\n') {
                    this.A++;
                    this.B = i13;
                } else if (c11 == '\r') {
                    t4();
                } else if (c11 != '\t') {
                    Q2(c11);
                }
            }
        }
    }

    private void x4() throws IOException {
        if ((this.f14825a & f54981t2) == 0) {
            N2(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f42433r >= this.f42435x && !X3()) {
            K2(" in a comment", null);
        }
        char[] cArr = this.f54985e2;
        int i11 = this.f42433r;
        this.f42433r = i11 + 1;
        char c11 = cArr[i11];
        if (c11 == '/') {
            y4();
        } else if (c11 == '*') {
            s4();
        } else {
            N2(c11, "was expecting either '*' or '/' for a comment");
        }
    }

    private void y4() throws IOException {
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                return;
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            int i12 = i11 + 1;
            this.f42433r = i12;
            char c11 = cArr[i11];
            if (c11 < ' ') {
                if (c11 == '\n') {
                    this.A++;
                    this.B = i12;
                    return;
                } else if (c11 == '\r') {
                    t4();
                    return;
                } else if (c11 != '\t') {
                    Q2(c11);
                }
            }
        }
    }

    protected char I4(String str, i iVar) throws IOException {
        if (this.f42433r >= this.f42435x && !X3()) {
            K2(str, iVar);
        }
        char[] cArr = this.f54985e2;
        int i11 = this.f42433r;
        this.f42433r = i11 + 1;
        return cArr[i11];
    }

    protected byte[] N3(com.fasterxml.jackson.core.a aVar) throws IOException {
        qo.c cVarI3 = i3();
        while (true) {
            if (this.f42433r >= this.f42435x) {
                Y3();
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            this.f42433r = i11 + 1;
            char c11 = cArr[i11];
            if (c11 > ' ') {
                int iG = aVar.g(c11);
                if (iG < 0) {
                    if (c11 == '\"') {
                        return cVarI3.s();
                    }
                    iG = d3(aVar, c11, 0);
                    if (iG < 0) {
                        continue;
                    }
                }
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr2 = this.f54985e2;
                int i12 = this.f42433r;
                this.f42433r = i12 + 1;
                char c12 = cArr2[i12];
                int iG2 = aVar.g(c12);
                if (iG2 < 0) {
                    iG2 = d3(aVar, c12, 1);
                }
                int i13 = (iG << 6) | iG2;
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr3 = this.f54985e2;
                int i14 = this.f42433r;
                this.f42433r = i14 + 1;
                char c13 = cArr3[i14];
                int iG3 = aVar.g(c13);
                if (iG3 < 0) {
                    if (iG3 != -2) {
                        if (c13 == '\"') {
                            cVarI3.f(i13 >> 4);
                            if (aVar.r()) {
                                this.f42433r--;
                                l3(aVar);
                            }
                            return cVarI3.s();
                        }
                        iG3 = d3(aVar, c13, 2);
                    }
                    if (iG3 == -2) {
                        if (this.f42433r >= this.f42435x) {
                            Y3();
                        }
                        char[] cArr4 = this.f54985e2;
                        int i15 = this.f42433r;
                        this.f42433r = i15 + 1;
                        char c14 = cArr4[i15];
                        if (!aVar.u(c14) && d3(aVar, c14, 3) != -2) {
                            throw H3(aVar, c14, 3, "expected padding character '" + aVar.p() + "'");
                        }
                        cVarI3.f(i13 >> 4);
                    }
                }
                int i16 = (i13 << 6) | iG3;
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr5 = this.f54985e2;
                int i17 = this.f42433r;
                this.f42433r = i17 + 1;
                char c15 = cArr5[i17];
                int iG4 = aVar.g(c15);
                if (iG4 < 0) {
                    if (iG4 != -2) {
                        if (c15 == '\"') {
                            cVarI3.k(i16 >> 2);
                            if (aVar.r()) {
                                this.f42433r--;
                                l3(aVar);
                            }
                            return cVarI3.s();
                        }
                        iG4 = d3(aVar, c15, 3);
                    }
                    if (iG4 == -2) {
                        cVarI3.k(i16 >> 2);
                    }
                }
                cVarI3.g((i16 << 6) | iG4);
            }
        }
    }

    protected final void O3() throws IOException {
        int i11 = this.f42433r;
        int i12 = this.f42435x;
        if (i11 < i12) {
            int[] iArr = f54983v2;
            int length = iArr.length;
            while (true) {
                char[] cArr = this.f54985e2;
                char c11 = cArr[i11];
                if (c11 >= length || iArr[c11] == 0) {
                    i11++;
                    if (i11 >= i12) {
                        break;
                    }
                } else if (c11 == '\"') {
                    p pVar = this.L;
                    int i13 = this.f42433r;
                    pVar.v(cArr, i13, i11 - i13);
                    this.f42433r = i11 + 1;
                    return;
                }
            }
        }
        p pVar2 = this.L;
        char[] cArr2 = this.f54985e2;
        int i14 = this.f42433r;
        pVar2.u(cArr2, i14, i11 - i14);
        this.f42433r = i11;
        P3();
    }

    protected void P3() throws IOException {
        char[] cArrP = this.L.p();
        int iQ = this.L.q();
        int[] iArr = f54983v2;
        int length = iArr.length;
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                K2(": was expecting closing quote for a string value", i.VALUE_STRING);
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            this.f42433r = i11 + 1;
            char cE3 = cArr[i11];
            if (cE3 < length && iArr[cE3] != 0) {
                if (cE3 == '\"') {
                    this.L.y(iQ);
                    return;
                } else if (cE3 == '\\') {
                    cE3 = e3();
                } else if (cE3 < ' ') {
                    u3(cE3, "string value");
                }
            }
            if (iQ >= cArrP.length) {
                cArrP = this.L.n();
                iQ = 0;
            }
            cArrP[iQ] = cE3;
            iQ++;
        }
    }

    protected final String Q3(i iVar) throws IOException {
        if (iVar == null) {
            return null;
        }
        int iC = iVar.c();
        return iC != 5 ? (iC == 6 || iC == 7 || iC == 8) ? this.L.k() : iVar.b() : this.F.b();
    }

    @Override // jo.c, com.fasterxml.jackson.core.g
    public final String R1() throws IOException {
        i iVar = this.f42449c;
        if (iVar != i.VALUE_STRING) {
            return Q3(iVar);
        }
        if (this.f54990j2) {
            this.f54990j2 = false;
            O3();
        }
        return this.L.k();
    }

    protected i R3() throws IOException {
        char[] cArrL = this.L.l();
        int iQ = this.L.q();
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                K2(": was expecting closing quote for a string value", i.VALUE_STRING);
            }
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            this.f42433r = i11 + 1;
            char cE3 = cArr[i11];
            if (cE3 <= '\\') {
                if (cE3 == '\\') {
                    cE3 = e3();
                } else if (cE3 <= '\'') {
                    if (cE3 == '\'') {
                        this.L.y(iQ);
                        return i.VALUE_STRING;
                    }
                    if (cE3 < ' ') {
                        u3(cE3, "string value");
                    }
                }
            }
            if (iQ >= cArrL.length) {
                cArrL = this.L.n();
                iQ = 0;
            }
            cArrL[iQ] = cE3;
            iQ++;
        }
    }

    @Override // com.fasterxml.jackson.core.g
    public byte[] S(com.fasterxml.jackson.core.a aVar) throws IOException {
        byte[] bArr;
        i iVar = this.f42449c;
        if (iVar == i.VALUE_EMBEDDED_OBJECT && (bArr = this.X) != null) {
            return bArr;
        }
        if (iVar != i.VALUE_STRING) {
            F2("Current token (" + this.f42449c + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f54990j2) {
            try {
                this.X = N3(aVar);
                this.f54990j2 = false;
            } catch (IllegalArgumentException e11) {
                throw e("Failed to decode VALUE_STRING as base64 (" + aVar + "): " + e11.getMessage());
            }
        } else if (this.X == null) {
            qo.c cVarI3 = i3();
            z2(R1(), cVarI3, aVar);
            this.X = cVarI3.s();
        }
        return this.X;
    }

    @Override // com.fasterxml.jackson.core.g
    public final char[] S1() throws IOException {
        i iVar = this.f42449c;
        if (iVar == null) {
            return null;
        }
        int iC = iVar.c();
        if (iC != 5) {
            if (iC != 6) {
                if (iC != 7 && iC != 8) {
                    return this.f42449c.a();
                }
            } else if (this.f54990j2) {
                this.f54990j2 = false;
                O3();
            }
            return this.L.r();
        }
        if (!this.N) {
            String strB = this.F.b();
            int length = strB.length();
            char[] cArr = this.M;
            if (cArr == null) {
                this.M = this.f42430o.f(length);
            } else if (cArr.length < length) {
                this.M = new char[length];
            }
            strB.getChars(0, length, this.M, 0);
            this.N = true;
        }
        return this.M;
    }

    protected i S3(int i11, boolean z11) throws IOException {
        return T3(i11, z11, false);
    }

    @Override // com.fasterxml.jackson.core.g
    public final int T1() throws IOException {
        i iVar = this.f42449c;
        if (iVar == null) {
            return 0;
        }
        int iC = iVar.c();
        if (iC == 5) {
            return this.F.b().length();
        }
        if (iC != 6) {
            if (iC != 7 && iC != 8) {
                return this.f42449c.a().length;
            }
        } else if (this.f54990j2) {
            this.f54990j2 = false;
            O3();
        }
        return this.L.z();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    protected com.fasterxml.jackson.core.i T3(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
        */

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.fasterxml.jackson.core.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int U1() throws java.io.IOException {
        /*
            r3 = this;
            com.fasterxml.jackson.core.i r0 = r3.f42449c
            r1 = 0
            if (r0 == 0) goto L24
            int r0 = r0.c()
            r2 = 6
            if (r0 == r2) goto L14
            r2 = 7
            if (r0 == r2) goto L1d
            r2 = 8
            if (r0 == r2) goto L1d
            goto L24
        L14:
            boolean r0 = r3.f54990j2
            if (r0 == 0) goto L1d
            r3.f54990j2 = r1
            r3.O3()
        L1d:
            qo.p r0 = r3.L
            int r0 = r0.s()
            return r0
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: no.f.U1():int");
    }

    protected String U3(int i11) throws IOException {
        if (i11 == 39 && (this.f14825a & f54979r2) != 0) {
            return g4();
        }
        if ((this.f14825a & f54980s2) == 0) {
            N2(i11, "was expecting double-quote to start field name");
        }
        int[] iArrH = ko.c.h();
        int length = iArrH.length;
        if (!(i11 < length ? iArrH[i11] == 0 : Character.isJavaIdentifierPart((char) i11))) {
            N2(i11, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i12 = this.f42433r;
        int i13 = this.f54989i2;
        int i14 = this.f42435x;
        if (i12 < i14) {
            do {
                char[] cArr = this.f54985e2;
                char c11 = cArr[i12];
                if (c11 < length) {
                    if (iArrH[c11] != 0) {
                        int i15 = this.f42433r - 1;
                        this.f42433r = i12;
                        return this.f54988h2.l(cArr, i15, i12 - i15, i13);
                    }
                } else if (!Character.isJavaIdentifierPart(c11)) {
                    int i16 = this.f42433r - 1;
                    this.f42433r = i12;
                    return this.f54988h2.l(this.f54985e2, i16, i12 - i16, i13);
                }
                i13 = (i13 * 33) + c11;
                i12++;
            } while (i12 < i14);
        }
        int i17 = this.f42433r - 1;
        this.f42433r = i12;
        return V3(i17, i13, iArrH);
    }

    @Override // com.fasterxml.jackson.core.g
    public com.fasterxml.jackson.core.f V1() {
        if (this.f42449c != i.FIELD_NAME) {
            return new com.fasterxml.jackson.core.f(b3(), -1L, this.C - 1, this.D, this.E);
        }
        return new com.fasterxml.jackson.core.f(b3(), -1L, this.f42437y + (this.f54991k2 - 1), this.f54992l2, this.f54993m2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.fasterxml.jackson.core.i W3(int r4) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: no.f.W3(int):com.fasterxml.jackson.core.i");
    }

    protected boolean X3() throws IOException {
        Reader reader = this.f54984d2;
        if (reader != null) {
            char[] cArr = this.f54985e2;
            int i11 = reader.read(cArr, 0, cArr.length);
            if (i11 > 0) {
                int i12 = this.f42435x;
                long j11 = i12;
                this.f42437y += j11;
                this.B -= i12;
                this.f54991k2 -= j11;
                this.f42433r = 0;
                this.f42435x = i11;
                return true;
            }
            a3();
            if (i11 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f42435x);
            }
        }
        return false;
    }

    protected void Y3() throws IOException {
        if (X3()) {
            return;
        }
        J2();
    }

    @Override // jo.b
    protected void a3() throws IOException {
        if (this.f54984d2 != null) {
            if (this.f42430o.k() || h2(g.a.AUTO_CLOSE_SOURCE)) {
                this.f54984d2.close();
            }
            this.f54984d2 = null;
        }
    }

    @Override // jo.c, com.fasterxml.jackson.core.g
    public final String b2() throws IOException {
        i iVar = this.f42449c;
        if (iVar != i.VALUE_STRING) {
            return iVar == i.FIELD_NAME ? i0() : super.c2(null);
        }
        if (this.f54990j2) {
            this.f54990j2 = false;
            O3();
        }
        return this.L.k();
    }

    protected final void b4(String str, int i11) throws IOException {
        int i12;
        int length = str.length();
        if (this.f42433r + length >= this.f42435x) {
            c4(str, i11);
            return;
        }
        do {
            if (this.f54985e2[this.f42433r] != str.charAt(i11)) {
                p4(str.substring(0, i11));
            }
            i12 = this.f42433r + 1;
            this.f42433r = i12;
            i11++;
        } while (i11 < length);
        char c11 = this.f54985e2[i12];
        if (c11 < '0' || c11 == ']' || c11 == '}') {
            return;
        }
        L3(str, i11, c11);
    }

    @Override // com.fasterxml.jackson.core.g
    public qo.i<m> c1() {
        return jo.b.f42426c2;
    }

    @Override // jo.c, com.fasterxml.jackson.core.g
    public final String c2(String str) throws IOException {
        i iVar = this.f42449c;
        if (iVar != i.VALUE_STRING) {
            return iVar == i.FIELD_NAME ? i0() : super.c2(str);
        }
        if (this.f54990j2) {
            this.f54990j2 = false;
            O3();
        }
        return this.L.k();
    }

    @Override // com.fasterxml.jackson.core.g
    public j d0() {
        return this.f54987g2;
    }

    @Override // jo.b
    protected char e3() throws IOException {
        if (this.f42433r >= this.f42435x && !X3()) {
            K2(" in character escape sequence", i.VALUE_STRING);
        }
        char[] cArr = this.f54985e2;
        int i11 = this.f42433r;
        this.f42433r = i11 + 1;
        char c11 = cArr[i11];
        if (c11 == '\"' || c11 == '/' || c11 == '\\') {
            return c11;
        }
        if (c11 == 'b') {
            return '\b';
        }
        if (c11 == 'f') {
            return '\f';
        }
        if (c11 == 'n') {
            return '\n';
        }
        if (c11 == 'r') {
            return '\r';
        }
        if (c11 == 't') {
            return '\t';
        }
        if (c11 != 'u') {
            return m3(c11);
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            if (this.f42433r >= this.f42435x && !X3()) {
                K2(" in character escape sequence", i.VALUE_STRING);
            }
            char[] cArr2 = this.f54985e2;
            int i14 = this.f42433r;
            this.f42433r = i14 + 1;
            char c12 = cArr2[i14];
            int iB = ko.c.b(c12);
            if (iB < 0) {
                N2(c12, "expected a hex-digit for character escape sequence");
            }
            i12 = (i12 << 4) | iB;
        }
        return (char) i12;
    }

    protected String g4() throws IOException {
        int i11 = this.f42433r;
        int i12 = this.f54989i2;
        int i13 = this.f42435x;
        if (i11 < i13) {
            int[] iArr = f54983v2;
            int length = iArr.length;
            do {
                char[] cArr = this.f54985e2;
                char c11 = cArr[i11];
                if (c11 != '\'') {
                    if (c11 < length && iArr[c11] != 0) {
                        break;
                    }
                    i12 = (i12 * 33) + c11;
                    i11++;
                } else {
                    int i14 = this.f42433r;
                    this.f42433r = i11 + 1;
                    return this.f54988h2.l(cArr, i14, i11 - i14, i12);
                }
            } while (i11 < i13);
        }
        int i15 = this.f42433r;
        this.f42433r = i11;
        return k4(i15, i12, 39);
    }

    @Override // com.fasterxml.jackson.core.g
    public com.fasterxml.jackson.core.f h0() {
        int i11 = (this.f42433r - this.B) + 1;
        return new com.fasterxml.jackson.core.f(b3(), -1L, ((long) this.f42433r) + this.f42437y, this.A, i11);
    }

    protected final i i4(boolean z11) throws IOException {
        if (!h2(d.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.h())) {
            return W3(46);
        }
        int i11 = this.f42433r;
        int i12 = i11 - 1;
        if (z11) {
            i12 = i11 - 2;
        }
        return h4(46, i12, i11, z11, 0);
    }

    protected final String j4() throws IOException {
        int i11 = this.f42433r;
        int i12 = this.f54989i2;
        int[] iArr = f54983v2;
        while (true) {
            if (i11 >= this.f42435x) {
                break;
            }
            char[] cArr = this.f54985e2;
            char c11 = cArr[i11];
            if (c11 >= iArr.length || iArr[c11] == 0) {
                i12 = (i12 * 33) + c11;
                i11++;
            } else if (c11 == '\"') {
                int i13 = this.f42433r;
                this.f42433r = i11 + 1;
                return this.f54988h2.l(cArr, i13, i11 - i13, i12);
            }
        }
        int i14 = this.f42433r;
        this.f42433r = i11;
        return k4(i14, i12, 34);
    }

    @Override // com.fasterxml.jackson.core.g
    public String n2() throws IOException {
        i iVarM4;
        this.Y = 0;
        i iVar = this.f42449c;
        i iVar2 = i.FIELD_NAME;
        if (iVar == iVar2) {
            e4();
            return null;
        }
        if (this.f54990j2) {
            z4();
        }
        int iA4 = A4();
        if (iA4 < 0) {
            close();
            this.f42449c = null;
            return null;
        }
        this.X = null;
        if (iA4 == 93 || iA4 == 125) {
            M3(iA4);
            return null;
        }
        if (this.F.q()) {
            iA4 = w4(iA4);
            if ((this.f14825a & f54975n2) != 0 && (iA4 == 93 || iA4 == 125)) {
                M3(iA4);
                return null;
            }
        }
        if (!this.F.h()) {
            D4();
            f4(iA4);
            return null;
        }
        E4();
        String strJ4 = iA4 == 34 ? j4() : U3(iA4);
        this.F.u(strJ4);
        this.f42449c = iVar2;
        int iU4 = u4();
        D4();
        if (iU4 == 34) {
            this.f54990j2 = true;
            this.H = i.VALUE_STRING;
            return strJ4;
        }
        if (iU4 == 43) {
            iVarM4 = h2(d.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.h()) ? m4(false) : W3(iU4);
        } else if (iU4 == 91) {
            iVarM4 = i.START_ARRAY;
        } else if (iU4 == 102) {
            Z3();
            iVarM4 = i.VALUE_FALSE;
        } else if (iU4 == 110) {
            a4();
            iVarM4 = i.VALUE_NULL;
        } else if (iU4 == 116) {
            d4();
            iVarM4 = i.VALUE_TRUE;
        } else if (iU4 == 123) {
            iVarM4 = i.START_OBJECT;
        } else if (iU4 == 45) {
            iVarM4 = m4(true);
        } else if (iU4 != 46) {
            switch (iU4) {
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                case 49:
                case 50:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    iVarM4 = n4(iU4);
                    break;
                default:
                    iVarM4 = W3(iU4);
                    break;
            }
        } else {
            iVarM4 = i4(false);
        }
        this.H = iVarM4;
        return strJ4;
    }

    protected final i n4(int i11) throws IOException {
        int i12 = this.f42433r;
        int i13 = i12 - 1;
        int i14 = this.f42435x;
        char c11 = '0';
        if (i11 == 48) {
            return l4(false, i13);
        }
        int i15 = 1;
        while (i12 < i14) {
            char c12 = c11;
            int i16 = i12 + 1;
            char c13 = this.f54985e2[i12];
            if (c13 < c12 || c13 > '9') {
                if (c13 == '.' || c13 == 'e' || c13 == 'E') {
                    this.f42433r = i16;
                    return h4(c13, i13, i16, false, i15);
                }
                this.f42433r = i12;
                if (this.F.i()) {
                    H4(c13);
                }
                this.L.v(this.f54985e2, i13, i12 - i13);
                return K3(false, i15);
            }
            i15++;
            i12 = i16;
            c11 = c12;
        }
        this.f42433r = i13;
        return l4(false, i13);
    }

    @Override // com.fasterxml.jackson.core.g
    public final String o2() throws IOException {
        if (this.f42449c != i.FIELD_NAME) {
            if (p2() == i.VALUE_STRING) {
                return R1();
            }
            return null;
        }
        this.N = false;
        i iVar = this.H;
        this.H = null;
        this.f42449c = iVar;
        if (iVar == i.VALUE_STRING) {
            if (this.f54990j2) {
                this.f54990j2 = false;
                O3();
            }
            return this.L.k();
        }
        if (iVar == i.START_ARRAY) {
            D3(this.D, this.E);
        } else if (iVar == i.START_OBJECT) {
            E3(this.D, this.E);
        }
        return null;
    }

    protected int o4(com.fasterxml.jackson.core.a aVar, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (this.f42433r >= this.f42435x) {
                Y3();
            }
            char[] cArr = this.f54985e2;
            int i13 = this.f42433r;
            this.f42433r = i13 + 1;
            char c11 = cArr[i13];
            if (c11 > ' ') {
                int iG = aVar.g(c11);
                if (iG < 0) {
                    if (c11 == '\"') {
                        break;
                    }
                    iG = d3(aVar, c11, 0);
                    if (iG < 0) {
                        continue;
                    }
                }
                if (i11 > length) {
                    i12 += i11;
                    outputStream.write(bArr, 0, i11);
                    i11 = 0;
                }
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr2 = this.f54985e2;
                int i14 = this.f42433r;
                this.f42433r = i14 + 1;
                char c12 = cArr2[i14];
                int iG2 = aVar.g(c12);
                if (iG2 < 0) {
                    iG2 = d3(aVar, c12, 1);
                }
                int i15 = (iG << 6) | iG2;
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr3 = this.f54985e2;
                int i16 = this.f42433r;
                this.f42433r = i16 + 1;
                char c13 = cArr3[i16];
                int iG3 = aVar.g(c13);
                if (iG3 < 0) {
                    if (iG3 != -2) {
                        if (c13 == '\"') {
                            int i17 = i11 + 1;
                            bArr[i11] = (byte) (i15 >> 4);
                            if (aVar.r()) {
                                this.f42433r--;
                                l3(aVar);
                            }
                            i11 = i17;
                        } else {
                            iG3 = d3(aVar, c13, 2);
                        }
                    }
                    if (iG3 == -2) {
                        if (this.f42433r >= this.f42435x) {
                            Y3();
                        }
                        char[] cArr4 = this.f54985e2;
                        int i18 = this.f42433r;
                        this.f42433r = i18 + 1;
                        char c14 = cArr4[i18];
                        if (!aVar.u(c14) && d3(aVar, c14, 3) != -2) {
                            throw H3(aVar, c14, 3, "expected padding character '" + aVar.p() + "'");
                        }
                        bArr[i11] = (byte) (i15 >> 4);
                        i11++;
                    }
                }
                int i19 = (i15 << 6) | iG3;
                if (this.f42433r >= this.f42435x) {
                    Y3();
                }
                char[] cArr5 = this.f54985e2;
                int i21 = this.f42433r;
                this.f42433r = i21 + 1;
                char c15 = cArr5[i21];
                int iG4 = aVar.g(c15);
                if (iG4 < 0) {
                    if (iG4 != -2) {
                        if (c15 == '\"') {
                            int i22 = i11 + 1;
                            bArr[i11] = (byte) (i19 >> 10);
                            i11 += 2;
                            bArr[i22] = (byte) (i19 >> 2);
                            if (aVar.r()) {
                                this.f42433r--;
                                l3(aVar);
                            }
                        } else {
                            iG4 = d3(aVar, c15, 3);
                        }
                    }
                    if (iG4 == -2) {
                        int i23 = i11 + 1;
                        bArr[i11] = (byte) (i19 >> 10);
                        i11 += 2;
                        bArr[i23] = (byte) (i19 >> 2);
                    }
                }
                int i24 = (i19 << 6) | iG4;
                bArr[i11] = (byte) (i24 >> 16);
                int i25 = i11 + 2;
                bArr[i11 + 1] = (byte) (i24 >> 8);
                i11 += 3;
                bArr[i25] = (byte) i24;
            }
        }
        this.f54990j2 = false;
        if (i11 <= 0) {
            return i12;
        }
        int i26 = i12 + i11;
        outputStream.write(bArr, 0, i11);
        return i26;
    }

    @Override // jo.c, com.fasterxml.jackson.core.g
    public final i p2() throws IOException {
        i iVarM4;
        i iVar = this.f42449c;
        i iVar2 = i.FIELD_NAME;
        if (iVar == iVar2) {
            return e4();
        }
        this.Y = 0;
        if (this.f54990j2) {
            z4();
        }
        int iA4 = A4();
        if (iA4 < 0) {
            close();
            this.f42449c = null;
            return null;
        }
        this.X = null;
        if (iA4 == 93 || iA4 == 125) {
            M3(iA4);
            return this.f42449c;
        }
        if (this.F.q()) {
            iA4 = w4(iA4);
            if ((this.f14825a & f54975n2) != 0 && (iA4 == 93 || iA4 == 125)) {
                M3(iA4);
                return this.f42449c;
            }
        }
        boolean zH = this.F.h();
        if (zH) {
            E4();
            this.F.u(iA4 == 34 ? j4() : U3(iA4));
            this.f42449c = iVar2;
            iA4 = u4();
        }
        D4();
        if (iA4 == 34) {
            this.f54990j2 = true;
            iVarM4 = i.VALUE_STRING;
        } else if (iA4 == 43) {
            iVarM4 = h2(d.ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS.h()) ? m4(false) : W3(iA4);
        } else if (iA4 == 91) {
            if (!zH) {
                D3(this.D, this.E);
            }
            iVarM4 = i.START_ARRAY;
        } else if (iA4 == 102) {
            Z3();
            iVarM4 = i.VALUE_FALSE;
        } else if (iA4 == 110) {
            a4();
            iVarM4 = i.VALUE_NULL;
        } else if (iA4 == 116) {
            d4();
            iVarM4 = i.VALUE_TRUE;
        } else if (iA4 == 123) {
            if (!zH) {
                E3(this.D, this.E);
            }
            iVarM4 = i.START_OBJECT;
        } else if (iA4 == 125) {
            N2(iA4, "expected a value");
            d4();
            iVarM4 = i.VALUE_TRUE;
        } else if (iA4 == 45) {
            iVarM4 = m4(true);
        } else if (iA4 != 46) {
            switch (iA4) {
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                case 49:
                case 50:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    iVarM4 = n4(iA4);
                    break;
                default:
                    iVarM4 = W3(iA4);
                    break;
            }
        } else {
            iVarM4 = i4(false);
        }
        if (zH) {
            this.H = iVarM4;
            return this.f42449c;
        }
        this.f42449c = iVarM4;
        return iVarM4;
    }

    protected void p4(String str) throws IOException {
        q4(str, v3());
    }

    protected void q4(String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f42433r >= this.f42435x && !X3()) {
                break;
            }
            char c11 = this.f54985e2[this.f42433r];
            if (!Character.isJavaIdentifierPart(c11)) {
                break;
            }
            this.f42433r++;
            sb2.append(c11);
            if (sb2.length() >= 256) {
                sb2.append("...");
                break;
            }
        }
        H2("Unrecognized token '%s': was expecting %s", sb2, str2);
    }

    @Override // jo.b
    protected void r3() throws IOException {
        char[] cArr;
        super.r3();
        this.f54988h2.r();
        if (!this.f54986f2 || (cArr = this.f54985e2) == null) {
            return;
        }
        this.f54985e2 = null;
        this.f42430o.o(cArr);
    }

    @Override // com.fasterxml.jackson.core.g
    public int s2(com.fasterxml.jackson.core.a aVar, OutputStream outputStream) throws IOException {
        if (!this.f54990j2 || this.f42449c != i.VALUE_STRING) {
            byte[] bArrS = S(aVar);
            outputStream.write(bArrS);
            return bArrS.length;
        }
        byte[] bArrD = this.f42430o.d();
        try {
            return o4(aVar, outputStream, bArrD);
        } finally {
            this.f42430o.l(bArrD);
        }
    }

    protected final void t4() throws IOException {
        if (this.f42433r < this.f42435x || X3()) {
            char[] cArr = this.f54985e2;
            int i11 = this.f42433r;
            if (cArr[i11] == '\n') {
                this.f42433r = i11 + 1;
            }
        }
        this.A++;
        this.B = this.f42433r;
    }

    protected final void z4() throws IOException {
        this.f54990j2 = false;
        int i11 = this.f42433r;
        int i12 = this.f42435x;
        char[] cArr = this.f54985e2;
        while (true) {
            if (i11 >= i12) {
                this.f42433r = i11;
                if (!X3()) {
                    K2(": was expecting closing quote for a string value", i.VALUE_STRING);
                }
                i11 = this.f42433r;
                i12 = this.f42435x;
            }
            int i13 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 <= '\\') {
                if (c11 == '\\') {
                    this.f42433r = i13;
                    e3();
                    i11 = this.f42433r;
                    i12 = this.f42435x;
                } else if (c11 <= '\"') {
                    if (c11 == '\"') {
                        this.f42433r = i13;
                        return;
                    } else if (c11 < ' ') {
                        this.f42433r = i13;
                        u3(c11, "string value");
                    }
                }
            }
            i11 = i13;
        }
    }

    public f(ko.f fVar, int i11, Reader reader, j jVar, oo.b bVar) {
        super(fVar, i11);
        this.f54984d2 = reader;
        this.f54985e2 = fVar.g();
        this.f42433r = 0;
        this.f42435x = 0;
        this.f54987g2 = jVar;
        this.f54988h2 = bVar;
        this.f54989i2 = bVar.m();
        this.f54986f2 = true;
    }
}
