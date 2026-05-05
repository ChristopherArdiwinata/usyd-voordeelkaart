package kf0;

import com.adyen.threeds2.R;
import jf0.i0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aA\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\r\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljf0/i0;", "Ljf0/h;", "bytes", "", "bytesOffset", "byteCount", "", "fromIndex", "toIndex", "a", "(Ljf0/i0;Ljf0/h;IIJJ)J", "Ljf0/e;", "", "c", "(Ljf0/e;Ljf0/h;IIJJ)Z", "okio"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final long a(i0 i0Var, jf0.h hVar, int i11, int i12, long j11, long j12) {
        kotlin.jvm.internal.s.i(i0Var, "<this>");
        jf0.h bytes = hVar;
        kotlin.jvm.internal.s.i(bytes, "bytes");
        int i13 = i11;
        long j13 = i12;
        jf0.b.b(bytes.F(), i13, j13);
        if (i0Var.f42045c) {
            throw new IllegalStateException("closed");
        }
        long jMax = j11;
        while (true) {
            long jB = a.b(i0Var.f42044b, bytes, jMax, j12, i13, i12);
            if (jB != -1) {
                return jB;
            }
            long size = (i0Var.f42044b.getSize() - j13) + 1;
            if (size >= j12) {
                return -1L;
            }
            long j14 = jMax;
            if (!c(i0Var.f42044b, hVar, i11, i12, j14, j12) || i0Var.f42043a.H1(i0Var.f42044b, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(j14, size);
            bytes = hVar;
            i13 = i11;
        }
    }

    public static /* synthetic */ long b(i0 i0Var, jf0.h hVar, int i11, int i12, long j11, long j12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            i12 = hVar.F();
        }
        return a(i0Var, hVar, i14, i12, j11, (i13 & 16) != 0 ? Long.MAX_VALUE : j12);
    }

    private static final boolean c(jf0.e eVar, jf0.h hVar, int i11, int i12, long j11, long j12) {
        if (eVar.getSize() < j12) {
            return true;
        }
        int iMax = (int) Math.max(1L, (eVar.getSize() - j12) + 1);
        int iMin = ((int) Math.min(i12, (eVar.getSize() - j11) + 1)) - 1;
        if (iMax > iMin) {
            return false;
        }
        int i13 = iMin;
        while (true) {
            jf0.e eVar2 = eVar;
            jf0.h hVar2 = hVar;
            int i14 = i11;
            if (eVar2.n0(eVar.getSize() - ((long) i13), hVar2, i14, i13)) {
                return true;
            }
            if (i13 == iMax) {
                return false;
            }
            i13--;
            eVar = eVar2;
            hVar = hVar2;
            i11 = i14;
        }
    }
}
