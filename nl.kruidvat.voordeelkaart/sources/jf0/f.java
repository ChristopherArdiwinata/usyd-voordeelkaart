package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000bH&¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u000bH&¢\u0006\u0004\b!\u0010\u001dJ\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0010H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0010H&¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\u0082\u0001\u0002,0ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, d2 = {"Ljf0/f;", "Ljf0/m0;", "Ljava/nio/channels/WritableByteChannel;", "Ljf0/h;", "byteString", "q0", "(Ljf0/h;)Ljf0/f;", "", "source", "write", "([B)Ljf0/f;", "", "offset", "byteCount", "([BII)Ljf0/f;", "Ljf0/n0;", "", "Q", "(Ljf0/n0;)J", "", "string", "f0", "(Ljava/lang/String;)Ljf0/f;", "beginIndex", "endIndex", "l0", "(Ljava/lang/String;II)Ljf0/f;", "b", "writeByte", "(I)Ljf0/f;", "s", "writeShort", "i", "writeInt", "v", "M0", "(J)Ljf0/f;", "r1", "Ll30/j0;", "flush", "()V", "Ljava/io/OutputStream;", "L1", "()Ljava/io/OutputStream;", "Ljf0/e;", "j", "()Ljf0/e;", "buffer", "Ljf0/h0;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f extends m0, WritableByteChannel {
    OutputStream L1();

    f M0(long v11) throws IOException;

    long Q(n0 source) throws IOException;

    f f0(String string) throws IOException;

    @Override // jf0.m0, java.io.Flushable
    void flush() throws IOException;

    e j();

    f l0(String string, int beginIndex, int endIndex) throws IOException;

    f q0(h byteString) throws IOException;

    f r1(long v11) throws IOException;

    f write(byte[] source) throws IOException;

    f write(byte[] source, int offset, int byteCount) throws IOException;

    f writeByte(int b11) throws IOException;

    f writeInt(int i11) throws IOException;

    f writeShort(int s11) throws IOException;
}
