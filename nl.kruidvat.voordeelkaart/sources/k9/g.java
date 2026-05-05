package k9;

import com.adyen.threeds2.R;
import kotlin.AbstractC1895y1;
import kotlin.Metadata;
import u70.l;

/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lu70/f;", "Le9/y1;", "a", "(Lu70/f;)Le9/y1;", "Lk9/f;", "c", "(Lu70/f;)Lk9/f;", "Lg40/p;", "kType", "", "b", "(Lu70/f;Lg40/p;)Z", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43456a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.STRING_NULLABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.BOOL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[f.DOUBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[f.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[f.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[f.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[f.INT_NULLABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[f.BOOL_NULLABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[f.DOUBLE_NULLABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[f.FLOAT_NULLABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[f.LONG_NULLABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[f.INT_ARRAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[f.BOOL_ARRAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[f.DOUBLE_ARRAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[f.FLOAT_ARRAY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[f.LONG_ARRAY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[f.ARRAY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[f.LIST.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[f.ENUM_NULLABLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f43456a = iArr;
        }
    }

    public static final AbstractC1895y1<?> a(u70.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        f fVarC = c(fVar);
        int[] iArr = a.f43456a;
        switch (iArr[fVarC.ordinal()]) {
            case 1:
                return e.f43444a.i();
            case 2:
                return AbstractC1895y1.f25285q;
            case 3:
                return AbstractC1895y1.f25272d;
            case 4:
                return AbstractC1895y1.f25282n;
            case 5:
                return e.f43444a.e();
            case 6:
                return AbstractC1895y1.f25279k;
            case 7:
                return AbstractC1895y1.f25276h;
            case 8:
                return h.b(fVar);
            case 9:
                return e.f43444a.g();
            case 10:
                return e.f43444a.a();
            case 11:
                return e.f43444a.d();
            case 12:
                return e.f43444a.f();
            case 13:
                return e.f43444a.h();
            case 14:
                return AbstractC1895y1.f25274f;
            case 15:
                return AbstractC1895y1.f25283o;
            case 16:
                return e.f43444a.b();
            case 17:
                return AbstractC1895y1.f25280l;
            case 18:
                return AbstractC1895y1.f25277i;
            case 19:
                int i11 = iArr[c(fVar.g(0)).ordinal()];
                return i11 != 1 ? i11 != 2 ? t.f43482t : e.f43444a.j() : AbstractC1895y1.f25286r;
            case 20:
                switch (iArr[c(fVar.g(0)).ordinal()]) {
                    case 1:
                        return AbstractC1895y1.f25287s;
                    case 2:
                        return e.f43444a.k();
                    case 3:
                        return AbstractC1895y1.f25275g;
                    case 4:
                        return AbstractC1895y1.f25284p;
                    case 5:
                        return e.f43444a.c();
                    case 6:
                        return AbstractC1895y1.f25281m;
                    case 7:
                        return AbstractC1895y1.f25278j;
                    case 8:
                        return h.c(fVar);
                    default:
                        return t.f43482t;
                }
            case 21:
                return h.d(fVar);
            default:
                return t.f43482t;
        }
    }

    public static final boolean b(u70.f fVar, g40.p kType) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(kType, "kType");
        if (fVar.b() != kType.e()) {
            return false;
        }
        s70.b<Object> bVarE = s70.q.e(kType);
        if (bVarE != null) {
            return kotlin.jvm.internal.s.e(fVar, bVarE.getDescriptor());
        }
        throw new IllegalStateException(("Cannot find KSerializer for [" + fVar.getSerialName() + "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration.").toString());
    }

    private static final f c(u70.f fVar) {
        String strP = x60.r.P(fVar.getSerialName(), "?", "", false, 4, null);
        return kotlin.jvm.internal.s.e(fVar.getKind(), l.b.f75371a) ? fVar.b() ? f.ENUM_NULLABLE : f.ENUM : kotlin.jvm.internal.s.e(strP, "kotlin.Int") ? fVar.b() ? f.INT_NULLABLE : f.INT : kotlin.jvm.internal.s.e(strP, "kotlin.Boolean") ? fVar.b() ? f.BOOL_NULLABLE : f.BOOL : kotlin.jvm.internal.s.e(strP, "kotlin.Double") ? fVar.b() ? f.DOUBLE_NULLABLE : f.DOUBLE : kotlin.jvm.internal.s.e(strP, "kotlin.Float") ? fVar.b() ? f.FLOAT_NULLABLE : f.FLOAT : kotlin.jvm.internal.s.e(strP, "kotlin.Long") ? fVar.b() ? f.LONG_NULLABLE : f.LONG : kotlin.jvm.internal.s.e(strP, "kotlin.String") ? fVar.b() ? f.STRING_NULLABLE : f.STRING : kotlin.jvm.internal.s.e(strP, "kotlin.IntArray") ? f.INT_ARRAY : kotlin.jvm.internal.s.e(strP, "kotlin.DoubleArray") ? f.DOUBLE_ARRAY : kotlin.jvm.internal.s.e(strP, "kotlin.BooleanArray") ? f.BOOL_ARRAY : kotlin.jvm.internal.s.e(strP, "kotlin.FloatArray") ? f.FLOAT_ARRAY : kotlin.jvm.internal.s.e(strP, "kotlin.LongArray") ? f.LONG_ARRAY : kotlin.jvm.internal.s.e(strP, "kotlin.Array") ? f.ARRAY : x60.r.V(strP, "kotlin.collections.ArrayList", false, 2, null) ? f.LIST : f.UNKNOWN;
    }
}
