package kotlin.collections;

import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0013\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u0019\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u001b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010!\u001a\u00020 *\u00020 2\u0006\u0010\u0010\u001a\u00020 2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\t*\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b'\u0010(\u001a9\u0010*\u001a\u00020)\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+\u001a-\u0010,\u001a\u00020)*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-\u001a-\u0010/\u001a\u00020)*\u00020\u001b2\u0006\u0010\u000b\u001a\u00020.2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b/\u00100\u001a-\u00103\u001a\u00020)*\u0002012\u0006\u0010\u000b\u001a\u0002022\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b3\u00104\u001a.\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b5\u00106\u001a\u001c\u00107\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b7\u00108\u001a6\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u00109\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b:\u0010;\u001a\u001c\u0010<\u001a\u00020\u0005*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b<\u0010=\u001a\u001c\u0010>\u001a\u00020\u001b*\u00020\u001b2\u0006\u00109\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b>\u0010?\u001a\u001c\u0010@\u001a\u00020\t*\u00020\t2\u0006\u00109\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b@\u0010A\u001a\u001c\u0010C\u001a\u00020B*\u00020B2\u0006\u00109\u001a\u00020BH\u0086\u0002¢\u0006\u0004\bC\u0010D\u001a\u001c\u0010E\u001a\u000201*\u0002012\u0006\u00109\u001a\u000201H\u0086\u0002¢\u0006\u0004\bE\u0010F\u001a\u0011\u0010G\u001a\u00020)*\u00020\u0005¢\u0006\u0004\bG\u0010H\u001a\u001f\u0010I\u001a\u00020)\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bI\u0010J\u001a%\u0010K\u001a\u00020)*\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\bK\u0010L\u001a;\u0010P\u001a\u00020)\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010O\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Mj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`N¢\u0006\u0004\bP\u0010Q\u001aO\u0010R\u001a\u00020)\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010O\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Mj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`N2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\bR\u0010S\u001a\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0005¢\u0006\u0004\bT\u0010U\u001a\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020.0\u0001*\u00020\u001b¢\u0006\u0004\bV\u0010W\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\t¢\u0006\u0004\b\u0000\u0010X\u001a\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0\u0001*\u00020B¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u0002020\u0001*\u000201¢\u0006\u0004\b\\\u0010]¨\u0006^"}, d2 = {"T", "", "", "f", "([Ljava/lang/Object;)Ljava/util/List;", "", "", "e", "([I)Ljava/util/List;", "", "", "element", "fromIndex", "toIndex", "g", "([FFII)I", "destination", "destinationOffset", "startIndex", "endIndex", "n", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", "i", "([B[BIII)[B", "l", "([I[IIII)[I", "", "m", "([J[JIII)[J", "k", "([F[FIII)[F", "", "j", "([C[CIII)[C", "v", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "t", "([BII)[B", "u", "([FII)[F", "Ll30/j0;", "y", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "w", "([IIII)V", "", "x", "([JJII)V", "", "", "z", "([ZZII)V", "J", "([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "G", "([II)[I", "elements", "K", "([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "([I[I)[I", "I", "([J[J)[J", "F", "([F[F)[F", "", "E", "([D[D)[D", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "([Z[Z)[Z", "M", "([I)V", "O", "([Ljava/lang/Object;)V", "N", "([III)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "([Ljava/lang/Object;Ljava/util/Comparator;)V", "Q", "([Ljava/lang/Object;Ljava/util/Comparator;II)V", "U", "([I)[Ljava/lang/Integer;", "V", "([J)[Ljava/lang/Long;", "([F)[Ljava/lang/Float;", "", m20.a.f49005b, "([D)[Ljava/lang/Double;", "R", "([Z)[Ljava/lang/Boolean;", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
public class q extends p {

    /* JADX INFO: compiled from: _ArraysJvm.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"kotlin/collections/q$a", "Lkotlin/collections/d;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "()Z", "element", "f", "(I)Z", "index", "g", "(I)Ljava/lang/Integer;", "h", "(I)I", "j", "c", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends d<Integer> implements RandomAccess {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f45073b;

        a(int[] iArr) {
            this.f45073b = iArr;
        }

        @Override // kotlin.collections.b
        /* JADX INFO: renamed from: c */
        public int get_size() {
            return this.f45073b.length;
        }

        @Override // kotlin.collections.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return f(((Number) obj).intValue());
            }
            return false;
        }

        public boolean f(int element) {
            return s.b0(this.f45073b, element);
        }

        @Override // kotlin.collections.d, java.util.List
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer get(int index) {
            return Integer.valueOf(this.f45073b[index]);
        }

        public int h(int element) {
            return s.w0(this.f45073b, element);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return h(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // kotlin.collections.b, java.util.Collection
        public boolean isEmpty() {
            return this.f45073b.length == 0;
        }

        public int j(int element) {
            return s.L0(this.f45073b, element);
        }

        @Override // kotlin.collections.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return j(((Number) obj).intValue());
            }
            return -1;
        }
    }

    public static /* synthetic */ void A(int[] iArr, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i12 = 0;
        }
        if ((i14 & 4) != 0) {
            i13 = iArr.length;
        }
        w(iArr, i11, i12, i13);
    }

    public static /* synthetic */ void B(long[] jArr, long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = jArr.length;
        }
        x(jArr, j11, i11, i12);
    }

    public static /* synthetic */ void C(Object[] objArr, Object obj, int i11, int i12, int i13, Object obj2) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = objArr.length;
        }
        y(objArr, obj, i11, i12);
    }

    public static /* synthetic */ void D(boolean[] zArr, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = zArr.length;
        }
        z(zArr, z11, i11, i12);
    }

    public static double[] E(double[] dArr, double[] elements) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = dArr.length;
        int length2 = elements.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(elements, 0, dArrCopyOf, length, length2);
        kotlin.jvm.internal.s.f(dArrCopyOf);
        return dArrCopyOf;
    }

    public static float[] F(float[] fArr, float[] elements) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = fArr.length;
        int length2 = elements.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(elements, 0, fArrCopyOf, length, length2);
        kotlin.jvm.internal.s.f(fArrCopyOf);
        return fArrCopyOf;
    }

    public static int[] G(int[] iArr, int i11) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i11;
        kotlin.jvm.internal.s.f(iArrCopyOf);
        return iArrCopyOf;
    }

    public static int[] H(int[] iArr, int[] elements) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        kotlin.jvm.internal.s.f(iArrCopyOf);
        return iArrCopyOf;
    }

    public static long[] I(long[] jArr, long[] elements) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = jArr.length;
        int length2 = elements.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(elements, 0, jArrCopyOf, length, length2);
        kotlin.jvm.internal.s.f(jArrCopyOf);
        return jArrCopyOf;
    }

    public static <T> T[] J(T[] tArr, T t11) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t11;
        kotlin.jvm.internal.s.f(tArr2);
        return tArr2;
    }

    public static <T> T[] K(T[] tArr, T[] elements) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = tArr.length;
        int length2 = elements.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(elements, 0, tArr2, length, length2);
        kotlin.jvm.internal.s.f(tArr2);
        return tArr2;
    }

    public static boolean[] L(boolean[] zArr, boolean[] elements) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        kotlin.jvm.internal.s.i(elements, "elements");
        int length = zArr.length;
        int length2 = elements.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(elements, 0, zArrCopyOf, length, length2);
        kotlin.jvm.internal.s.f(zArrCopyOf);
        return zArrCopyOf;
    }

    public static void M(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static void N(int[] iArr, int i11, int i12) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        Arrays.sort(iArr, i11, i12);
    }

    public static final <T> void O(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static <T> void P(T[] tArr, Comparator<? super T> comparator) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static <T> void Q(T[] tArr, Comparator<? super T> comparator, int i11, int i12) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(comparator, "comparator");
        Arrays.sort(tArr, i11, i12, comparator);
    }

    public static Boolean[] R(boolean[] zArr) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolArr[i11] = Boolean.valueOf(zArr[i11]);
        }
        return boolArr;
    }

    public static Double[] S(double[] dArr) {
        kotlin.jvm.internal.s.i(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            dArr2[i11] = Double.valueOf(dArr[i11]);
        }
        return dArr2;
    }

    public static Float[] T(float[] fArr) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            fArr2[i11] = Float.valueOf(fArr[i11]);
        }
        return fArr2;
    }

    public static Integer[] U(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            numArr[i11] = Integer.valueOf(iArr[i11]);
        }
        return numArr;
    }

    public static Long[] V(long[] jArr) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            lArr[i11] = Long.valueOf(jArr[i11]);
        }
        return lArr;
    }

    public static List<Integer> e(int[] iArr) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        return new a(iArr);
    }

    public static <T> List<T> f(T[] tArr) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        List<T> listA = t.a(tArr);
        kotlin.jvm.internal.s.h(listA, "asList(...)");
        return listA;
    }

    public static final int g(float[] fArr, float f11, int i11, int i12) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        return Arrays.binarySearch(fArr, i11, i12, f11);
    }

    public static /* synthetic */ int h(float[] fArr, float f11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = fArr.length;
        }
        return g(fArr, f11, i11, i12);
    }

    public static byte[] i(byte[] bArr, byte[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(bArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static char[] j(char[] cArr, char[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(cArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(cArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static float[] k(float[] fArr, float[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(fArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static int[] l(int[] iArr, int[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(iArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static long[] m(long[] jArr, long[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(jArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static <T> T[] n(T[] tArr, T[] destination, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        kotlin.jvm.internal.s.i(destination, "destination");
        System.arraycopy(tArr, i12, destination, i11, i13 - i12);
        return destination;
    }

    public static /* synthetic */ byte[] o(byte[] bArr, byte[] bArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = bArr.length;
        }
        return i(bArr, bArr2, i11, i12, i13);
    }

    public static /* synthetic */ float[] p(float[] fArr, float[] fArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = fArr.length;
        }
        return k(fArr, fArr2, i11, i12, i13);
    }

    public static /* synthetic */ int[] q(int[] iArr, int[] iArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = iArr.length;
        }
        return l(iArr, iArr2, i11, i12, i13);
    }

    public static /* synthetic */ long[] r(long[] jArr, long[] jArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = jArr.length;
        }
        return m(jArr, jArr2, i11, i12, i13);
    }

    public static /* synthetic */ Object[] s(Object[] objArr, Object[] objArr2, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = objArr.length;
        }
        return n(objArr, objArr2, i11, i12, i13);
    }

    public static byte[] t(byte[] bArr, int i11, int i12) {
        kotlin.jvm.internal.s.i(bArr, "<this>");
        o.c(i12, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12);
        kotlin.jvm.internal.s.h(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static float[] u(float[] fArr, int i11, int i12) {
        kotlin.jvm.internal.s.i(fArr, "<this>");
        o.c(i12, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i11, i12);
        kotlin.jvm.internal.s.h(fArrCopyOfRange, "copyOfRange(...)");
        return fArrCopyOfRange;
    }

    public static <T> T[] v(T[] tArr, int i11, int i12) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        o.c(i12, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i11, i12);
        kotlin.jvm.internal.s.h(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    public static final void w(int[] iArr, int i11, int i12, int i13) {
        kotlin.jvm.internal.s.i(iArr, "<this>");
        Arrays.fill(iArr, i12, i13, i11);
    }

    public static void x(long[] jArr, long j11, int i11, int i12) {
        kotlin.jvm.internal.s.i(jArr, "<this>");
        Arrays.fill(jArr, i11, i12, j11);
    }

    public static <T> void y(T[] tArr, T t11, int i11, int i12) {
        kotlin.jvm.internal.s.i(tArr, "<this>");
        Arrays.fill(tArr, i11, i12, t11);
    }

    public static final void z(boolean[] zArr, boolean z11, int i11, int i12) {
        kotlin.jvm.internal.s.i(zArr, "<this>");
        Arrays.fill(zArr, i11, i12, z11);
    }
}
