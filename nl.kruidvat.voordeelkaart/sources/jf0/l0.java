package jf0;

import com.adyen.threeds2.R;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0010¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010+J/\u0010,\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0003H\u0010¢\u0006\u0004\b2\u0010\u001fJ\u001a\u00104\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u0010\u001dJ\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\rR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Ljf0/l0;", "Ljf0/h;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "Q", "()Ljf0/h;", "", "a", "()Ljava/lang/String;", "n", "K", "algorithm", "c", "(Ljava/lang/String;)Ljf0/h;", "", "beginIndex", "endIndex", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(II)Ljf0/h;", "pos", "", "s", "(I)B", "l", "()I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()[B", "Ljf0/e;", "buffer", "offset", "byteCount", "Ll30/j0;", "N", "(Ljf0/e;II)V", "other", "otherOffset", "", "y", "(ILjf0/h;II)Z", "z", "(I[BII)Z", "fromIndex", "p", "([BI)I", "u", "r", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "f", "[[B", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()[[B", "g", "[I", "O", "()[I", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final transient byte[][] segments;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final transient int[] directory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(byte[][] segments, int[] directory) {
        super(h.f42025e.getData());
        kotlin.jvm.internal.s.i(segments, "segments");
        kotlin.jvm.internal.s.i(directory, "directory");
        this.segments = segments;
        this.directory = directory;
    }

    private final h Q() {
        return new h(L());
    }

    @Override // jf0.h
    public h H(int beginIndex, int endIndex) {
        int iD = b.d(this, endIndex);
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex=" + beginIndex + " < 0").toString());
        }
        if (iD > F()) {
            throw new IllegalArgumentException(("endIndex=" + iD + " > length(" + F() + ')').toString());
        }
        int i11 = iD - beginIndex;
        if (i11 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iD + " < beginIndex=" + beginIndex).toString());
        }
        if (beginIndex == 0 && iD == F()) {
            return this;
        }
        if (beginIndex == iD) {
            return h.f42025e;
        }
        int iB = kf0.g.b(this, beginIndex);
        int iB2 = kf0.g.b(this, iD - 1);
        byte[][] bArr = (byte[][]) kotlin.collections.n.v(getSegments(), iB, iB2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iB <= iB2) {
            int i12 = iB;
            int i13 = 0;
            while (true) {
                iArr[i13] = Math.min(getDirectory()[i12] - beginIndex, i11);
                int i14 = i13 + 1;
                iArr[i13 + bArr.length] = getDirectory()[getSegments().length + i12];
                if (i12 == iB2) {
                    break;
                }
                i12++;
                i13 = i14;
            }
        }
        int i15 = iB != 0 ? getDirectory()[iB - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (beginIndex - i15);
        return new l0(bArr, iArr);
    }

    @Override // jf0.h
    public h K() {
        return Q().K();
    }

    @Override // jf0.h
    public byte[] L() {
        byte[] bArr = new byte[F()];
        int length = getSegments().length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int i14 = getDirectory()[length + i11];
            int i15 = getDirectory()[i11];
            int i16 = i15 - i12;
            kotlin.collections.n.i(getSegments()[i11], bArr, i13, i14, i14 + i16);
            i13 += i16;
            i11++;
            i12 = i15;
        }
        return bArr;
    }

    @Override // jf0.h
    public void N(e buffer, int offset, int byteCount) {
        kotlin.jvm.internal.s.i(buffer, "buffer");
        int i11 = offset + byteCount;
        int iB = kf0.g.b(this, offset);
        while (offset < i11) {
            int i12 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i13 = getDirectory()[iB] - i12;
            int i14 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i11, i13 + i12) - offset;
            int i15 = i14 + (offset - i12);
            j0 j0Var = new j0(getSegments()[iB], i15, i15 + iMin, true, false);
            j0 j0Var2 = buffer.head;
            if (j0Var2 == null) {
                j0Var.prev = j0Var;
                j0Var.next = j0Var;
                buffer.head = j0Var;
            } else {
                kotlin.jvm.internal.s.f(j0Var2);
                j0 j0Var3 = j0Var2.prev;
                kotlin.jvm.internal.s.f(j0Var3);
                j0Var3.c(j0Var);
            }
            offset += iMin;
            iB++;
        }
        buffer.R1(buffer.getSize() + ((long) byteCount));
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final int[] getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final byte[][] getSegments() {
        return this.segments;
    }

    @Override // jf0.h
    public String a() {
        return Q().a();
    }

    @Override // jf0.h
    public h c(String algorithm) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.s.i(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments().length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = getDirectory()[length + i11];
            int i14 = getDirectory()[i11];
            messageDigest.update(getSegments()[i11], i13, i14 - i12);
            i11++;
            i12 = i14;
        }
        byte[] bArrDigest = messageDigest.digest();
        kotlin.jvm.internal.s.f(bArrDigest);
        return new h(bArrDigest);
    }

    @Override // jf0.h
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof h) {
            h hVar = (h) other;
            if (hVar.F() == F() && y(0, hVar, 0, F())) {
                return true;
            }
        }
        return false;
    }

    @Override // jf0.h
    public int hashCode() {
        int hashCode = getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = getSegments().length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            int i14 = getDirectory()[length + i11];
            int i15 = getDirectory()[i11];
            byte[] bArr = getSegments()[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        B(i12);
        return i12;
    }

    @Override // jf0.h
    public int l() {
        return getDirectory()[getSegments().length - 1];
    }

    @Override // jf0.h
    public String n() {
        return Q().n();
    }

    @Override // jf0.h
    public int p(byte[] other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        return Q().p(other, fromIndex);
    }

    @Override // jf0.h
    public byte[] r() {
        return L();
    }

    @Override // jf0.h
    public byte s(int pos) {
        b.b(getDirectory()[getSegments().length - 1], pos, 1L);
        int iB = kf0.g.b(this, pos);
        return getSegments()[iB][(pos - (iB == 0 ? 0 : getDirectory()[iB - 1])) + getDirectory()[getSegments().length + iB]];
    }

    @Override // jf0.h
    public String toString() {
        return Q().toString();
    }

    @Override // jf0.h
    public int u(byte[] other, int fromIndex) {
        kotlin.jvm.internal.s.i(other, "other");
        return Q().u(other, fromIndex);
    }

    @Override // jf0.h
    public boolean y(int offset, h other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.s.i(other, "other");
        if (offset < 0 || offset > F() - byteCount) {
            return false;
        }
        int i11 = byteCount + offset;
        int iB = kf0.g.b(this, offset);
        while (offset < i11) {
            int i12 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i13 = getDirectory()[iB] - i12;
            int i14 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i11, i13 + i12) - offset;
            if (!other.z(otherOffset, getSegments()[iB], i14 + (offset - i12), iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }

    @Override // jf0.h
    public boolean z(int offset, byte[] other, int otherOffset, int byteCount) {
        kotlin.jvm.internal.s.i(other, "other");
        if (offset < 0 || offset > F() - byteCount || otherOffset < 0 || otherOffset > other.length - byteCount) {
            return false;
        }
        int i11 = byteCount + offset;
        int iB = kf0.g.b(this, offset);
        while (offset < i11) {
            int i12 = iB == 0 ? 0 : getDirectory()[iB - 1];
            int i13 = getDirectory()[iB] - i12;
            int i14 = getDirectory()[getSegments().length + iB];
            int iMin = Math.min(i11, i13 + i12) - offset;
            if (!b.a(getSegments()[iB], i14 + (offset - i12), other, otherOffset, iMin)) {
                return false;
            }
            otherOffset += iMin;
            offset += iMin;
            iB++;
        }
        return true;
    }
}
