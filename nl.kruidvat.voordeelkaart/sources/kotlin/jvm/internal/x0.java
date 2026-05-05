package kotlin.jvm.internal;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TypeReference.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u001dB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b#\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR\u001c\u00100\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lkotlin/jvm/internal/x0;", "Lg40/p;", "Lg40/e;", "classifier", "", "Lg40/r;", "arguments", "platformTypeUpperBound", "", "flags", "<init>", "(Lg40/e;Ljava/util/List;Lg40/p;I)V", "", "isMarkedNullable", "(Lg40/e;Ljava/util/List;Z)V", "convertPrimitiveToWrapper", "", "g", "(Z)Ljava/lang/String;", "f", "(Lg40/r;)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lg40/e;", "d", "()Lg40/e;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Lg40/p;", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lg40/p;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "I", "getFlags$kotlin_stdlib", "getFlags$kotlin_stdlib$annotations", "Ljava/lang/Class;", "k", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "e", "()Z", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x0 implements g40.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g40.e classifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<g40.r> arguments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g40.p platformTypeUpperBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int flags;

    /* JADX INFO: compiled from: TypeReference.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45140a;

        static {
            int[] iArr = new int[g40.s.values().length];
            try {
                iArr[g40.s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g40.s.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g40.s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45140a = iArr;
        }
    }

    public x0(g40.e classifier, List<g40.r> arguments, g40.p pVar, int i11) {
        s.i(classifier, "classifier");
        s.i(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = pVar;
        this.flags = i11;
    }

    private final String f(g40.r rVar) {
        String strValueOf;
        if (rVar.d() == null) {
            return "*";
        }
        g40.p pVarC = rVar.c();
        x0 x0Var = pVarC instanceof x0 ? (x0) pVarC : null;
        if (x0Var == null || (strValueOf = x0Var.g(true)) == null) {
            strValueOf = String.valueOf(rVar.c());
        }
        int i11 = b.f45140a[rVar.d().ordinal()];
        if (i11 == 1) {
            return strValueOf;
        }
        if (i11 == 2) {
            return "in " + strValueOf;
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    private final String g(boolean convertPrimitiveToWrapper) {
        g40.e classifier = getClassifier();
        g40.d dVar = classifier instanceof g40.d ? (g40.d) classifier : null;
        Class<?> clsB = dVar != null ? y30.a.b(dVar) : null;
        String str = (clsB == null ? getClassifier().toString() : (this.flags & 4) != 0 ? "kotlin.Nothing" : clsB.isArray() ? k(clsB) : (convertPrimitiveToWrapper && clsB.isPrimitive()) ? y30.a.c((g40.d) getClassifier()).getName() : clsB.getName()) + (c().isEmpty() ? "" : kotlin.collections.u.C0(c(), ", ", "<", ">", 0, null, new z30.l() { // from class: kotlin.jvm.internal.w0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return x0.j(this.f45134a, (g40.r) obj);
            }
        }, 24, null)) + (e() ? "?" : "");
        g40.p pVar = this.platformTypeUpperBound;
        if (!(pVar instanceof x0)) {
            return str;
        }
        String strG = ((x0) pVar).g(true);
        if (s.e(strG, str)) {
            return str;
        }
        if (s.e(strG, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strG + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(x0 x0Var, g40.r it) {
        s.i(it, "it");
        return x0Var.f(it);
    }

    private final String k(Class<?> cls) {
        return s.e(cls, boolean[].class) ? "kotlin.BooleanArray" : s.e(cls, char[].class) ? "kotlin.CharArray" : s.e(cls, byte[].class) ? "kotlin.ByteArray" : s.e(cls, short[].class) ? "kotlin.ShortArray" : s.e(cls, int[].class) ? "kotlin.IntArray" : s.e(cls, float[].class) ? "kotlin.FloatArray" : s.e(cls, long[].class) ? "kotlin.LongArray" : s.e(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Override // g40.p
    public List<g40.r> c() {
        return this.arguments;
    }

    @Override // g40.p
    /* JADX INFO: renamed from: d, reason: from getter */
    public g40.e getClassifier() {
        return this.classifier;
    }

    @Override // g40.p
    public boolean e() {
        return (this.flags & 1) != 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) other;
        return s.e(getClassifier(), x0Var.getClassifier()) && s.e(c(), x0Var.c()) && s.e(this.platformTypeUpperBound, x0Var.platformTypeUpperBound) && this.flags == x0Var.flags;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + c().hashCode()) * 31) + Integer.hashCode(this.flags);
    }

    public String toString() {
        return g(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x0(g40.e classifier, List<g40.r> arguments, boolean z11) {
        this(classifier, arguments, null, z11 ? 1 : 0);
        s.i(classifier, "classifier");
        s.i(arguments, "arguments");
    }
}
