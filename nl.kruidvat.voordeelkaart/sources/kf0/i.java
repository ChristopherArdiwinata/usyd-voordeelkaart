package kf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import jf0.n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FixedLengthSource.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lkf0/i;", "Ljf0/n;", "Ljf0/n0;", "delegate", "", "size", "", "truncate", "<init>", "(Ljf0/n0;JZ)V", "Ljf0/e;", "newSize", "Ll30/j0;", "f", "(Ljf0/e;J)V", "sink", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "b", "J", "c", "Z", "d", "bytesReceived", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends jf0.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean truncate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long bytesReceived;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n0 delegate, long j11, boolean z11) {
        super(delegate);
        kotlin.jvm.internal.s.i(delegate, "delegate");
        this.size = j11;
        this.truncate = z11;
    }

    private final void f(jf0.e eVar, long j11) throws IOException {
        jf0.e eVar2 = new jf0.e();
        eVar2.Q(eVar);
        eVar.c0(eVar2, j11);
        eVar2.e();
    }

    @Override // jf0.n, jf0.n0
    public long H1(jf0.e sink, long byteCount) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        long j11 = this.bytesReceived;
        long j12 = this.size;
        if (j11 > j12) {
            byteCount = 0;
        } else if (this.truncate) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            byteCount = Math.min(byteCount, j13);
        }
        long jH1 = super.H1(sink, byteCount);
        if (jH1 != -1) {
            this.bytesReceived += jH1;
        }
        long j14 = this.bytesReceived;
        long j15 = this.size;
        if ((j14 >= j15 || jH1 != -1) && j14 <= j15) {
            return jH1;
        }
        if (jH1 > 0 && j14 > j15) {
            f(sink, sink.getSize() - (this.bytesReceived - this.size));
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}
