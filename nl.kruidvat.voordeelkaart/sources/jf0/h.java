package jf0;

import com.adyen.threeds2.R;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ByteString.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0016\u0018\u0000 Q2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\fJ#\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0013H\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\"\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0010¢\u0006\u0004\b(\u0010)J/\u0010-\u001a\u00020,2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b-\u0010.J/\u0010/\u001a\u00020,2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020,2\u0006\u00101\u001a\u00020\u0000¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020,2\u0006\u00104\u001a\u00020\u0000¢\u0006\u0004\b5\u00103J!\u00107\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00002\b\b\u0002\u00106\u001a\u00020\u0013H\u0007¢\u0006\u0004\b7\u00108J!\u00109\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u0013H\u0017¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00002\b\b\u0002\u00106\u001a\u00020\u0013H\u0007¢\u0006\u0004\b;\u00108J!\u0010<\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u0013H\u0017¢\u0006\u0004\b<\u0010:J\u001a\u0010>\u001a\u00020,2\b\u0010*\u001a\u0004\u0018\u00010=H\u0096\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0013H\u0016¢\u0006\u0004\b@\u0010\u001fJ\u0018\u0010A\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010D\u001a\u0004\bE\u0010!R\"\u0010@\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010F\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010IR$\u0010N\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010J\u001a\u0004\bK\u0010\t\"\u0004\bL\u0010MR\u0011\u0010P\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\bO\u0010\u001f¨\u0006R"}, d2 = {"Ljf0/h;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "M", "()Ljava/lang/String;", "a", m20.a.f49006c, "()Ljf0/h;", "E", "algorithm", "c", "(Ljava/lang/String;)Ljf0/h;", "n", "K", "", "beginIndex", "endIndex", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(II)Ljf0/h;", "pos", "", "s", "(I)B", "index", "i", "l", "()I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()[B", "r", "Ljf0/e;", "buffer", "offset", "byteCount", "Ll30/j0;", "N", "(Ljf0/e;II)V", "other", "otherOffset", "", "y", "(ILjf0/h;II)Z", "z", "(I[BII)Z", "prefix", "G", "(Ljf0/h;)Z", "suffix", "h", "fromIndex", "o", "(Ljf0/h;I)I", "p", "([BI)I", "t", "u", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "b", "(Ljf0/h;)I", "toString", "[B", "j", "I", "k", "B", "(I)V", "Ljava/lang/String;", "m", "C", "(Ljava/lang/String;)V", "utf8", "F", "size", "d", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class h implements Serializable, Comparable<h> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f42025e = new h(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final byte[] data;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private transient int hashCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private transient String utf8;

    /* JADX INFO: renamed from: jf0.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ByteString.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljf0/h$a;", "", "<init>", "()V", "", "", "data", "Ljf0/h;", "d", "([B)Ljf0/h;", "", "offset", "byteCount", "e", "([BII)Ljf0/h;", "", "c", "(Ljava/lang/String;)Ljf0/h;", "Ljava/nio/charset/Charset;", "charset", "b", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Ljf0/h;", "a", "", "serialVersionUID", "J", "EMPTY", "Ljf0/h;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ h f(Companion companion, byte[] bArr, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = b.c();
            }
            return companion.e(bArr, i11, i12);
        }

        public final h a(String str) {
            kotlin.jvm.internal.s.i(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 2;
                bArr[i11] = (byte) ((kf0.c.b(str.charAt(i12)) << 4) + kf0.c.b(str.charAt(i12 + 1)));
            }
            return new h(bArr);
        }

        public final h b(String str, Charset charset) {
            kotlin.jvm.internal.s.i(str, "<this>");
            kotlin.jvm.internal.s.i(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.s.h(bytes, "getBytes(...)");
            return new h(bytes);
        }

        public final h c(String str) {
            kotlin.jvm.internal.s.i(str, "<this>");
            h hVar = new h(r0.a(str));
            hVar.C(str);
            return hVar;
        }

        public final h d(byte... data) {
            kotlin.jvm.internal.s.i(data, "data");
            byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
            kotlin.jvm.internal.s.h(bArrCopyOf, "copyOf(...)");
            return new h(bArrCopyOf);
        }

        public final h e(byte[] bArr, int i11, int i12) {
            kotlin.jvm.internal.s.i(bArr, "<this>");
            int iE = b.e(bArr, i12);
            b.b(bArr.length, i11, iE);
            return new h(kotlin.collections.n.t(bArr, i11, iE + i11));
        }

        private Companion() {
        }
    }

    public h(byte[] data) {
        kotlin.jvm.internal.s.i(data, "data");
        this.data = data;
    }

    public static /* synthetic */ h J(h hVar, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = b.c();
        }
        return hVar.H(i11, i12);
    }

    public static final h d(String str) {
        return INSTANCE.c(str);
    }

    public static /* synthetic */ int q(h hVar, h hVar2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return hVar.o(hVar2, i11);
    }

    public static /* synthetic */ int v(h hVar, h hVar2, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i12 & 2) != 0) {
            i11 = b.c();
        }
        return hVar.t(hVar2, i11);
    }

    public static final h x(byte... bArr) {
        return INSTANCE.d(bArr);
    }

    public final void B(int i11) {
        this.hashCode = i11;
    }

    public final void C(String str) {
        this.utf8 = str;
    }

    public final h D() {
        return c("SHA-1");
    }

    public final h E() {
        return c("SHA-256");
    }

    public final int F() {
        return l();
    }

    public final boolean G(h prefix) {
        kotlin.jvm.internal.s.i(prefix, "prefix");
        return y(0, prefix, 0, prefix.F());
    }

    public h H(int beginIndex, int endIndex) {
        int iD = b.d(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iD <= getData().length) {
            if (iD - beginIndex >= 0) {
                return (beginIndex == 0 && iD == getData().length) ? this : new h(kotlin.collections.n.t(getData(), beginIndex, iD));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    public h K() {
        for (int i11 = 0; i11 < getData().length; i11++) {
            byte b11 = getData()[i11];
            if (b11 >= 65 && b11 <= 90) {
                byte[] data = getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                kotlin.jvm.internal.s.h(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i11] = (byte) (b11 + 32);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 65 && b12 <= 90) {
                        bArrCopyOf[i12] = (byte) (b12 + 32);
                    }
                }
                return new h(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] L() {
        byte[] data = getData();
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        kotlin.jvm.internal.s.h(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public String M() {
        String utf8 = getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String strC = r0.c(r());
        C(strC);
        return strC;
    }

    public void N(e buffer, int offset, int byteCount) {
        kotlin.jvm.internal.s.i(buffer, "buffer");
        kf0.b.c(this, buffer, offset, byteCount);
    }

    public String a() {
        return a.b(getData(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(h other) {
        kotlin.jvm.internal.s.i(other, "other");
        int iF = F();
        int iF2 = other.F();
        int iMin = Math.min(iF, iF2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = i(i11) & 255;
            int i13 = other.i(i11) & 255;
            if (i12 != i13) {
                return i12 < i13 ? -1 : 1;
            }
        }
        if (iF == iF2) {
            return 0;
        }
        return iF < iF2 ? -1 : 1;
    }

    public h c(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.s.i(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, F());
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.s.f(bArrDigest);
        return new h(bArrDigest);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof h) {
            h hVar = (h) other;
            if (hVar.F() == getData().length && hVar.z(0, getData(), 0, getData().length)) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(h suffix) {
        kotlin.jvm.internal.s.i(suffix, "suffix");
        return y(F() - suffix.F(), suffix, 0, suffix.F());
    }

    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(getData());
        B(iHashCode);
        return iHashCode;
    }

    public final byte i(int index) {
        return s(index);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getHashCode() {
        return this.hashCode;
    }

    public int l() {
        return getData().length;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getUtf8() {
        return this.utf8;
    }

    public String n() {
        char[] cArr = new char[getData().length * 2];
        int i11 = 0;
        for (byte b11 : getData()) {
            int i12 = i11 + 1;
            cArr[i11] = kf0.b.d()[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = kf0.b.d()[b11 & 15];
        }
        return x60.r.z(cArr);
    }

    public final int o(h other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        return p(other.r(), fromIndex);
    }

    public int p(byte[] other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        int length = getData().length - other.length;
        int iMax = Math.max(fromIndex, 0);
        if (iMax > length) {
            return -1;
        }
        while (!b.a(getData(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] r() {
        return getData();
    }

    public byte s(int pos) {
        return getData()[pos];
    }

    public final int t(h other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        return u(other.r(), fromIndex);
    }

    public String toString() {
        if (getData().length == 0) {
            return "[size=0]";
        }
        int iB = kf0.b.b(getData(), 64);
        if (iB != -1) {
            String strM = M();
            String strSubstring = strM.substring(0, iB);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            String strP = x60.r.P(x60.r.P(x60.r.P(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iB >= strM.length()) {
                return "[text=" + strP + ']';
            }
            return "[size=" + getData().length + " text=" + strP + "…]";
        }
        if (getData().length <= 64) {
            return "[hex=" + n() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(getData().length);
        sb2.append(" hex=");
        int iD = b.d(this, 64);
        if (iD <= getData().length) {
            if (iD < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb2.append((iD == getData().length ? this : new h(kotlin.collections.n.t(getData(), 0, iD))).n());
            sb2.append("…]");
            return sb2.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + getData().length + ')').toString());
    }

    public int u(byte[] other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        for (int iMin = Math.min(b.d(this, fromIndex), getData().length - other.length); -1 < iMin; iMin--) {
            if (b.a(getData(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean y(int offset, h other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.s.i(other, "other");
        return other.z(otherOffset, getData(), offset, byteCount);
    }

    public boolean z(int offset, byte[] other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.s.i(other, "other");
        return offset >= 0 && offset <= getData().length - byteCount && otherOffset >= 0 && otherOffset <= other.length - byteCount && b.a(getData(), offset, other, otherOffset, byteCount);
    }
}
