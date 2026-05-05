package y70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import u70.l;
import x70.JsonConfiguration;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00012B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u000f\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J=\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+2\b\u00108\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010!J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u00104J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u001aH\u0016¢\u0006\u0004\bC\u0010\u001cJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010'J\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b0\u0010[R\u001a\u0010_\u001a\u00020\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010]\u001a\u0004\bV\u0010^R\u0016\u0010a\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010`R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010eR\u0016\u0010i\u001a\u0004\u0018\u00010g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010h¨\u0006j"}, d2 = {"Ly70/i0;", "Lx70/g;", "", "Lv70/a;", "Lx70/b;", "json", "Ly70/q0;", "mode", "Ly70/a;", "lexer", "Lu70/f;", "descriptor", "Ly70/i0$a;", "discriminatorHolder", "<init>", "(Lx70/b;Ly70/q0;Ly70/a;Lu70/f;Ly70/i0$a;)V", "", "unknownKey", "", "T", "(Ly70/i0$a;Ljava/lang/String;)Z", "Ll30/j0;", m20.a.f49005b, "(Lu70/f;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()V", "", "O", "()I", "index", "M", "(Lu70/f;I)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lu70/f;)I", "key", "R", "(Lu70/f;Ljava/lang/String;)Z", "N", "Q", "()Ljava/lang/String;", "Lx70/h;", "e", "()Lx70/h;", "Ls70/a;", "deserializer", "u", "(Ls70/a;)Ljava/lang/Object;", "Lv70/c;", "d", "(Lu70/f;)Lv70/c;", "a", "E", "()Z", "", "h", "()Ljava/lang/Void;", "previousValue", "l", "(Lu70/f;ILs70/a;Ljava/lang/Object;)Ljava/lang/Object;", "C", "v", "", "G", "()B", "", "r", "()S", "f", "", "i", "()J", "", "s", "()F", "", "t", "()D", "", "w", "()C", "A", "Lv70/e;", m20.a.f49006c, "(Lu70/f;)Lv70/e;", "enumDescriptor", "m", "b", "Lx70/b;", "c", "()Lx70/b;", "Ly70/q0;", "Ly70/a;", "Lz70/c;", "Lz70/c;", "()Lz70/c;", "serializersModule", "I", "currentIndex", "g", "Ly70/i0$a;", "Lx70/f;", "Lx70/f;", "configuration", "Ly70/v;", "Ly70/v;", "elementMarker", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class i0 extends v70.a implements x70.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x70.b json;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final q0 mode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final JsonReader lexer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z70.c serializersModule;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a discriminatorHolder;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final v elementMarker;

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ly70/i0$a;", "", "", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public String discriminatorToSkip;

        public a(String str) {
            this.discriminatorToSkip = str;
        }
    }

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90172a;

        static {
            int[] iArr = new int[q0.values().length];
            try {
                iArr[q0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[q0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f90172a = iArr;
        }
    }

    public i0(x70.b json, q0 mode, JsonReader lexer, u70.f descriptor, a aVar) {
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(mode, "mode");
        kotlin.jvm.internal.s.i(lexer, "lexer");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this.json = json;
        this.mode = mode;
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
        this.currentIndex = -1;
        this.discriminatorHolder = aVar;
        JsonConfiguration jsonConfigurationC = json.getConfiguration();
        this.configuration = jsonConfigurationC;
        this.elementMarker = jsonConfigurationC.getExplicitNulls() ? null : new v(descriptor);
    }

    private final void L() {
        if (this.lexer.F() != 4) {
            return;
        }
        JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean M(u70.f descriptor, int index) {
        String strG;
        x70.b bVar = this.json;
        boolean zJ = descriptor.j(index);
        u70.f fVarG = descriptor.g(index);
        if (zJ && !fVarG.b() && this.lexer.N(true)) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(fVarG.getKind(), l.b.f75371a) || ((fVarG.b() && this.lexer.N(false)) || (strG = this.lexer.G(this.configuration.getIsLenient())) == null)) {
            return false;
        }
        int iJ = y.j(fVarG, bVar, strG);
        boolean z11 = !bVar.getConfiguration().getExplicitNulls() && fVarG.b();
        if (iJ == -3 && (zJ || z11)) {
            this.lexer.q();
            return true;
        }
        return false;
    }

    private final int N() {
        boolean zM = this.lexer.M();
        if (!this.lexer.f()) {
            if (!zM || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            w.f(this.lexer, "array");
            throw new KotlinNothingValueException();
        }
        int i11 = this.currentIndex;
        if (i11 != -1 && !zM) {
            JsonReader.z(this.lexer, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i12 = i11 + 1;
        this.currentIndex = i12;
        return i12;
    }

    private final int O() {
        int i11 = this.currentIndex;
        boolean zM = false;
        boolean z11 = i11 % 2 != 0;
        if (!z11) {
            this.lexer.m(':');
        } else if (i11 != -1) {
            zM = this.lexer.M();
        }
        if (!this.lexer.f()) {
            if (!zM || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            w.g(this.lexer, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z11) {
            if (this.currentIndex == -1) {
                JsonReader jsonReader = this.lexer;
                int i12 = jsonReader.currentPosition;
                if (zM) {
                    JsonReader.z(jsonReader, "Unexpected leading comma", i12, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                JsonReader jsonReader2 = this.lexer;
                boolean z12 = zM;
                int i13 = jsonReader2.currentPosition;
                if (!z12) {
                    JsonReader.z(jsonReader2, "Expected comma after the key-value pair", i13, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i14 = this.currentIndex + 1;
        this.currentIndex = i14;
        return i14;
    }

    private final int P(u70.f descriptor) {
        int iJ;
        boolean zM;
        boolean zM2 = this.lexer.M();
        while (true) {
            boolean z11 = true;
            if (!this.lexer.f()) {
                if (zM2 && !this.json.getConfiguration().getAllowTrailingComma()) {
                    w.g(this.lexer, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                v vVar = this.elementMarker;
                if (vVar != null) {
                    return vVar.d();
                }
                return -1;
            }
            String strQ = Q();
            this.lexer.m(':');
            iJ = y.j(descriptor, this.json, strQ);
            if (iJ == -3) {
                zM = false;
            } else {
                if (!this.configuration.getCoerceInputValues() || !M(descriptor, iJ)) {
                    break;
                }
                zM = this.lexer.M();
                z11 = false;
            }
            zM2 = z11 ? R(descriptor, strQ) : zM;
        }
        v vVar2 = this.elementMarker;
        if (vVar2 != null) {
            vVar2.c(iJ);
        }
        return iJ;
    }

    private final String Q() {
        return this.configuration.getIsLenient() ? this.lexer.t() : this.lexer.j();
    }

    private final boolean R(u70.f descriptor, String key) {
        if (y.n(descriptor, this.json) || T(this.discriminatorHolder, key)) {
            this.lexer.I(this.configuration.getIsLenient());
        } else {
            this.lexer.path.b();
            this.lexer.A(key);
        }
        return this.lexer.M();
    }

    private final void S(u70.f descriptor) {
        while (C(descriptor) != -1) {
        }
    }

    private final boolean T(a aVar, String str) {
        if (aVar == null || !kotlin.jvm.internal.s.e(aVar.discriminatorToSkip, str)) {
            return false;
        }
        aVar.discriminatorToSkip = null;
        return true;
    }

    @Override // v70.a, v70.e
    public String A() {
        return this.configuration.getIsLenient() ? this.lexer.t() : this.lexer.q();
    }

    @Override // v70.c
    public int C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        int i11 = b.f90172a[this.mode.ordinal()];
        int iN = i11 != 2 ? i11 != 4 ? N() : P(descriptor) : O();
        if (this.mode != q0.MAP) {
            this.lexer.path.g(iN);
        }
        return iN;
    }

    @Override // v70.a, v70.e
    public v70.e D(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return k0.b(descriptor) ? new u(this.lexer, this.json) : super.D(descriptor);
    }

    @Override // v70.a, v70.e
    public boolean E() {
        v vVar = this.elementMarker;
        return ((vVar != null ? vVar.getIsUnmarkedNull() : false) || JsonReader.O(this.lexer, false, 1, null)) ? false : true;
    }

    @Override // v70.a, v70.e
    public byte G() {
        long jN = this.lexer.n();
        byte b11 = (byte) jN;
        if (jN == b11) {
            return b11;
        }
        JsonReader.z(this.lexer, "Failed to parse byte for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // v70.a, v70.c
    public void a(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (descriptor.getElementsCount() == 0 && y.n(descriptor, this.json)) {
            S(descriptor);
        }
        if (this.lexer.M() && !this.json.getConfiguration().getAllowTrailingComma()) {
            w.f(this.lexer, "");
            throw new KotlinNothingValueException();
        }
        this.lexer.m(this.mode.end);
        this.lexer.path.b();
    }

    @Override // v70.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public z70.c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // x70.g
    /* JADX INFO: renamed from: c, reason: from getter */
    public final x70.b getJson() {
        return this.json;
    }

    @Override // v70.a, v70.e
    public v70.c d(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        q0 q0VarB = r0.b(this.json, descriptor);
        this.lexer.path.c(descriptor);
        this.lexer.m(q0VarB.begin);
        L();
        int i11 = b.f90172a[q0VarB.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3) ? new i0(this.json, q0VarB, this.lexer, descriptor, this.discriminatorHolder) : (this.mode == q0VarB && this.json.getConfiguration().getExplicitNulls()) ? this : new i0(this.json, q0VarB, this.lexer, descriptor, this.discriminatorHolder);
    }

    @Override // x70.g
    public x70.h e() {
        return new g0(this.json.getConfiguration(), this.lexer).e();
    }

    @Override // v70.a, v70.e
    public int f() {
        long jN = this.lexer.n();
        int i11 = (int) jN;
        if (jN == i11) {
            return i11;
        }
        JsonReader.z(this.lexer, "Failed to parse int for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // v70.a, v70.e
    public Void h() {
        return null;
    }

    @Override // v70.a, v70.e
    public long i() {
        return this.lexer.n();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // v70.a, v70.c
    public <T> T l(u70.f descriptor, int index, s70.a<? extends T> deserializer, T previousValue) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        boolean z11 = this.mode == q0.MAP && (index & 1) == 0;
        if (z11) {
            this.lexer.path.d();
        }
        T t11 = (T) super.l(descriptor, index, deserializer, previousValue);
        if (z11) {
            this.lexer.path.f(t11);
        }
        return t11;
    }

    @Override // v70.a, v70.e
    public int m(u70.f enumDescriptor) {
        kotlin.jvm.internal.s.i(enumDescriptor, "enumDescriptor");
        return y.k(enumDescriptor, this.json, A(), " at path " + this.lexer.path.a());
    }

    @Override // v70.a, v70.e
    public short r() {
        long jN = this.lexer.n();
        short s11 = (short) jN;
        if (jN == s11) {
            return s11;
        }
        JsonReader.z(this.lexer, "Failed to parse short for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // v70.a, v70.e
    public float s() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            float f11 = Float.parseFloat(strS);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(f11) <= Float.MAX_VALUE) {
                return f11;
            }
            w.j(this.lexer, Float.valueOf(f11));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'float' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // v70.a, v70.e
    public double t() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            double d11 = Double.parseDouble(strS);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues() || Math.abs(d11) <= Double.MAX_VALUE) {
                return d11;
            }
            w.j(this.lexer, Double.valueOf(d11));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'double' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0157  */
    @Override // v70.a, v70.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T u(s70.a<? extends T> r12) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y70.i0.u(s70.a):java.lang.Object");
    }

    @Override // v70.a, v70.e
    public boolean v() {
        return this.lexer.h();
    }

    @Override // v70.a, v70.e
    public char w() {
        String strS = this.lexer.s();
        if (strS.length() == 1) {
            return strS.charAt(0);
        }
        JsonReader.z(this.lexer, "Expected single char, but got '" + strS + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
