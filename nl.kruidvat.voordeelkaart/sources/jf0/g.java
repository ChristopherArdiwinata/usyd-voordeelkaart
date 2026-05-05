package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020/H&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020/2\u0006\u00104\u001a\u00020\tH&¢\u0006\u0004\b5\u00101J\u0017\u00108\u001a\u00020/2\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001fH&¢\u0006\u0004\b;\u0010<J'\u0010?\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\tH&¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001fH&¢\u0006\u0004\bB\u0010<J\u001f\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001fH&¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0000H&¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH&¢\u0006\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0005\u0082\u0001\u0002\u0003Mø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0001"}, d2 = {"Ljf0/g;", "Ljf0/n0;", "Ljava/nio/channels/ReadableByteChannel;", "Ljf0/e;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Ljf0/e;", "", "a1", "()Z", "", "byteCount", "Ll30/j0;", "K0", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", "B0", "", "readInt", "()I", "x1", "E0", "()J", "N1", "skip", "Ljf0/h;", "Q0", "(J)Ljf0/h;", "Ljf0/d0;", "options", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljf0/d0;)I", "", "Y0", "()[B", "w0", "(J)[B", "Ljf0/m0;", "sink", "w1", "(Ljf0/m0;)J", "", "N0", "(J)Ljava/lang/String;", "s0", "()Ljava/lang/String;", "limit", "U", "Ljava/nio/charset/Charset;", "charset", "o1", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "W", "(Ljf0/h;)J", "fromIndex", "toIndex", "F1", "(Ljf0/h;JJ)J", "targetBytes", "u0", "offset", "G", "(JLjf0/h;)Z", "peek", "()Ljf0/g;", "Ljava/io/InputStream;", "Q1", "()Ljava/io/InputStream;", "j", "buffer", "Ljf0/i0;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface g extends n0, ReadableByteChannel {
    short B0() throws IOException;

    long E0() throws IOException;

    long F1(h bytes, long fromIndex, long toIndex) throws IOException;

    boolean G(long offset, h bytes) throws IOException;

    @l30.e
    e H();

    void K0(long byteCount) throws IOException;

    int L(d0 options) throws IOException;

    String N0(long byteCount) throws IOException;

    long N1() throws IOException;

    h Q0(long byteCount) throws IOException;

    InputStream Q1();

    String U(long limit) throws IOException;

    long W(h bytes) throws IOException;

    byte[] Y0() throws IOException;

    boolean a1() throws IOException;

    e j();

    String o1(Charset charset) throws IOException;

    g peek();

    byte readByte() throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;

    boolean request(long byteCount) throws IOException;

    String s0() throws IOException;

    void skip(long byteCount) throws IOException;

    long u0(h targetBytes) throws IOException;

    byte[] w0(long byteCount) throws IOException;

    long w1(m0 sink) throws IOException;

    int x1() throws IOException;
}
