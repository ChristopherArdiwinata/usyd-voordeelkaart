package jf0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¬\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u0010\"J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u0002042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020,2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020A2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020A2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020A2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020AH\u0016¢\u0006\u0004\bL\u0010CJ\u0017\u0010N\u001a\u00020A2\u0006\u0010M\u001a\u00020\u000fH\u0016¢\u0006\u0004\bN\u0010EJ\u000f\u0010O\u001a\u00020,H\u0016¢\u0006\u0004\bO\u0010.J\u000f\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020P2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010>\u001a\u00020PH\u0016¢\u0006\u0004\bU\u0010VJ'\u0010W\u001a\u00020,2\u0006\u0010>\u001a\u00020P2\u0006\u0010\u001c\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020,H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010W\u001a\u00020,2\u0006\u0010>\u001a\u00020YH\u0016¢\u0006\u0004\bW\u0010ZJ\r\u0010[\u001a\u00020\u0011¢\u0006\u0004\b[\u0010\u0006J\u0017\u0010\\\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\\\u0010\u0013J\u0017\u0010^\u001a\u00020\u00002\u0006\u0010]\u001a\u000204H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00002\u0006\u0010`\u001a\u00020AH\u0016¢\u0006\u0004\ba\u0010bJ'\u0010e\u001a\u00020\u00002\u0006\u0010`\u001a\u00020A2\u0006\u0010c\u001a\u00020,2\u0006\u0010d\u001a\u00020,H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00002\u0006\u0010g\u001a\u00020,H\u0016¢\u0006\u0004\bh\u0010iJ\u001f\u0010j\u001a\u00020\u00002\u0006\u0010`\u001a\u00020A2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bj\u0010kJ/\u0010l\u001a\u00020\u00002\u0006\u0010`\u001a\u00020A2\u0006\u0010c\u001a\u00020,2\u0006\u0010d\u001a\u00020,2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00002\u0006\u0010n\u001a\u00020PH\u0016¢\u0006\u0004\bo\u0010pJ'\u0010q\u001a\u00020\u00002\u0006\u0010n\u001a\u00020P2\u0006\u0010\u001c\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020,H\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020,2\u0006\u0010n\u001a\u00020YH\u0016¢\u0006\u0004\bs\u0010ZJ\u0017\u0010u\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020tH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020\u00002\u0006\u0010w\u001a\u00020,H\u0016¢\u0006\u0004\bx\u0010iJ\u0017\u0010y\u001a\u00020\u00002\u0006\u0010!\u001a\u00020,H\u0016¢\u0006\u0004\by\u0010iJ\u0017\u0010{\u001a\u00020\u00002\u0006\u0010z\u001a\u00020,H\u0016¢\u0006\u0004\b{\u0010iJ\u0017\u0010}\u001a\u00020\u00002\u0006\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\u00002\u0006\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u007f\u0010~J\u001c\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0080\u0001\u001a\u00020,H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u00020\u00112\u0006\u0010n\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\"\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J,\u0010\u008a\u0001\u001a\u00020\u000f2\u0006\u0010w\u001a\u00020#2\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\u0007\u0010\u0089\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001b\u0010\u008d\u0001\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u000204H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J$\u0010\u008f\u0001\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u0002042\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J-\u0010\u0091\u0001\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u0002042\u0007\u0010\u0088\u0001\u001a\u00020\u000f2\u0007\u0010\u0089\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020\u000f2\u0007\u0010\u0093\u0001\u001a\u000204H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u008e\u0001J$\u0010\u0095\u0001\u001a\u00020\u000f2\u0007\u0010\u0093\u0001\u001a\u0002042\u0007\u0010\u0088\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0090\u0001J#\u0010\u0096\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u000204H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J4\u0010\u0099\u0001\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u0002042\u0007\u0010\u0098\u0001\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020,H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0006J\u0011\u0010\u009c\u0001\u001a\u00020\fH\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u000eJ\u0011\u0010\u009d\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0006J\u0013\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001f\u0010£\u0001\u001a\u00020\f2\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0096\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b¥\u0001\u0010.J\u0011\u0010¦\u0001\u001a\u00020AH\u0016¢\u0006\u0005\b¦\u0001\u0010CJ\u000f\u0010§\u0001\u001a\u00020\u0000¢\u0006\u0005\b§\u0001\u0010\bJ\u0011\u0010¨\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b¨\u0001\u0010\bJ\u000f\u0010©\u0001\u001a\u000204¢\u0006\u0005\b©\u0001\u00106J\u0018\u0010ª\u0001\u001a\u0002042\u0006\u0010\u0010\u001a\u00020,¢\u0006\u0006\bª\u0001\u0010«\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R/\u0010±\u0001\u001a\u00020\u000f2\u0007\u0010¯\u0001\u001a\u00020\u000f8G@@X\u0086\u000e¢\u0006\u0015\n\u0005\bw\u0010°\u0001\u001a\u0005\b±\u0001\u0010\"\"\u0005\b²\u0001\u0010\u0013R\u0016\u0010´\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\b¨\u0006µ\u0001"}, d2 = {"Ljf0/e;", "Ljf0/g;", "Ljf0/f;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Ljf0/e;", "Ljava/io/OutputStream;", "L1", "()Ljava/io/OutputStream;", "", "a1", "()Z", "", "byteCount", "Ll30/j0;", "K0", "(J)V", "request", "(J)Z", "peek", "()Ljf0/g;", "Ljava/io/InputStream;", "Q1", "()Ljava/io/InputStream;", "out", "offset", "z", "(Ljf0/e;JJ)Ljf0/e;", "f2", "(Ljava/io/OutputStream;J)Ljf0/e;", "s", "()J", "", "readByte", "()B", "pos", "E", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "T0", "B0", "x1", "E0", "N1", "Ljf0/h;", "v0", "()Ljf0/h;", "Q0", "(J)Ljf0/h;", "Ljf0/d0;", "options", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ljf0/d0;)I", "Ljf0/m0;", "sink", "w1", "(Ljf0/m0;)J", "", "c1", "()Ljava/lang/String;", "N0", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "o1", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "b1", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "s0", "limit", "U", "d1", "", "Y0", "()[B", "w0", "(J)[B", "C0", "([B)V", "read", "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "e", "skip", "byteString", "V1", "(Ljf0/h;)Ljf0/e;", "string", "h2", "(Ljava/lang/String;)Ljf0/e;", "beginIndex", "endIndex", "i2", "(Ljava/lang/String;II)Ljf0/e;", "codePoint", "j2", "(I)Ljf0/e;", "e2", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Ljf0/e;", "d2", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Ljf0/e;", "source", "W1", "([B)Ljf0/e;", "X1", "([BII)Ljf0/e;", "write", "Ljf0/n0;", "Q", "(Ljf0/n0;)J", "b", "Y1", "c2", "i", "b2", "v", "Z1", "(J)Ljf0/e;", "a2", "minimumCapacity", "Ljf0/j0;", "U1", "(I)Ljf0/j0;", "c0", "(Ljf0/e;J)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "fromIndex", "toIndex", m20.a.f49005b, "(BJJ)J", "bytes", "W", "(Ljf0/h;)J", "h0", "(Ljf0/h;J)J", "F1", "(Ljf0/h;JJ)J", "targetBytes", "u0", "i0", "G", "(JLjf0/h;)Z", "bytesOffset", "n0", "(JLjf0/h;II)Z", "flush", "isOpen", "close", "Ljf0/o0;", "o", "()Ljf0/o0;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "u", "k", "S1", "T1", "(I)Ljf0/h;", "a", "Ljf0/j0;", "head", "value", "J", "size", "R1", "j", "buffer", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements g, f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public j0 head;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Ljf0/e$a;", "Ljava/io/Closeable;", "<init>", "()V", "Ll30/j0;", "close", "Ljf0/e;", "a", "Ljf0/e;", "buffer", "Ljf0/j0;", "b", "Ljf0/j0;", "getSegment$okio", "()Ljf0/j0;", "e", "(Ljf0/j0;)V", "segment", "", "c", "J", "offset", "", "d", "[B", "data", "", "I", "start", "f", "end", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public e buffer;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private j0 segment;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public byte[] data;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public long offset = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public int start = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            e(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final void e(j0 j0Var) {
            this.segment = j0Var;
        }
    }

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jf0/e$c", "Ljava/io/OutputStream;", "", "b", "Ll30/j0;", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b11) {
            e.this.writeByte(b11);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            kotlin.jvm.internal.s.i(data, "data");
            e.this.write(data, offset, byteCount);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ e g2(e eVar, OutputStream outputStream, long j11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            j11 = eVar.size;
        }
        return eVar.f2(outputStream, j11);
    }

    @Override // jf0.g
    public short B0() throws EOFException {
        return jf0.b.h(readShort());
    }

    public void C0(byte[] sink) throws EOFException {
        kotlin.jvm.internal.s.i(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    public final byte E(long pos) {
        jf0.b.b(getSize(), pos, 1L);
        j0 j0Var = this.head;
        if (j0Var == null) {
            kotlin.jvm.internal.s.f(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                j0Var = j0Var.prev;
                kotlin.jvm.internal.s.f(j0Var);
                size -= (long) (j0Var.limit - j0Var.pos);
            }
            kotlin.jvm.internal.s.f(j0Var);
            return j0Var.data[(int) ((((long) j0Var.pos) + pos) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (j0Var.limit - j0Var.pos)) + j11;
            if (j12 > pos) {
                kotlin.jvm.internal.s.f(j0Var);
                return j0Var.data[(int) ((((long) j0Var.pos) + pos) - j11)];
            }
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            j11 = j12;
        }
    }

    @Override // jf0.g
    public long E0() throws EOFException {
        return jf0.b.g(T0());
    }

    @Override // jf0.g
    public long F1(h bytes, long fromIndex, long toIndex) throws IOException {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return kf0.a.c(this, bytes, fromIndex, toIndex, 0, 0, 24, null);
    }

    @Override // jf0.g
    public boolean G(long offset, h bytes) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return n0(offset, bytes, 0, bytes.F());
    }

    @Override // jf0.n0
    public long H1(e sink, long byteCount) {
        kotlin.jvm.internal.s.i(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.c0(this, byteCount);
        return byteCount;
    }

    @Override // jf0.g
    public void K0(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    @Override // jf0.g
    public int L(d0 options) throws EOFException {
        kotlin.jvm.internal.s.i(options, "options");
        int i11 = kf0.a.i(this, options, false, 2, null);
        if (i11 == -1) {
            return -1;
        }
        skip(options.getByteStrings()[i11].F());
        return i11;
    }

    @Override // jf0.f
    public OutputStream L1() {
        return new c();
    }

    @Override // jf0.g
    public String N0(long byteCount) throws EOFException {
        return b1(byteCount, x60.d.UTF_8);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // jf0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long N1() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.getSize()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb1
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            jf0.j0 r6 = r14.head
            kotlin.jvm.internal.s.f(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            jf0.e r0 = new jf0.e
            r0.<init>()
            jf0.e r0 = r0.r1(r4)
            jf0.e r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.c1()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = jf0.b.i(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            jf0.j0 r7 = r6.b()
            r14.head = r7
            jf0.k0.b(r6)
            goto La1
        L9f:
            r6.pos = r8
        La1:
            if (r1 != 0) goto La7
            jf0.j0 r6 = r14.head
            if (r6 != 0) goto Ld
        La7:
            long r1 = r14.getSize()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.R1(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jf0.e.N1():long");
    }

    @Override // jf0.f
    public long Q(n0 source) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        long j11 = 0;
        while (true) {
            long jH1 = source.H1(this, 8192L);
            if (jH1 == -1) {
                return j11;
            }
            j11 += jH1;
        }
    }

    @Override // jf0.g
    public h Q0(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF) {
            return new h(w0(byteCount));
        }
        h hVarT1 = T1((int) byteCount);
        skip(byteCount);
        return hVarT1;
    }

    @Override // jf0.g
    public InputStream Q1() {
        return new b();
    }

    public final void R1(long j11) {
        this.size = j11;
    }

    public long S(byte b11, long fromIndex, long toIndex) {
        j0 j0Var;
        int i11;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (j0Var = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                j0Var = j0Var.prev;
                kotlin.jvm.internal.s.f(j0Var);
                size -= (long) (j0Var.limit - j0Var.pos);
            }
            while (size < toIndex) {
                byte[] bArr = j0Var.data;
                int iMin = (int) Math.min(j0Var.limit, (((long) j0Var.pos) + toIndex) - size);
                i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11) {
                        i11++;
                    }
                }
                size += (long) (j0Var.limit - j0Var.pos);
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (j0Var.limit - j0Var.pos)) + size;
            if (j11 > fromIndex) {
                break;
            }
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            size = j11;
        }
        while (size < toIndex) {
            byte[] bArr2 = j0Var.data;
            int iMin2 = (int) Math.min(j0Var.limit, (((long) j0Var.pos) + toIndex) - size);
            i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] != b11) {
                    i11++;
                }
            }
            size += (long) (j0Var.limit - j0Var.pos);
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            fromIndex = size;
        }
        return -1L;
        return ((long) (i11 - j0Var.pos)) + size;
    }

    public final h S1() {
        if (getSize() <= 2147483647L) {
            return T1((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    public long T0() throws EOFException {
        if (getSize() < 8) {
            throw new EOFException();
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        int i11 = j0Var.pos;
        int i12 = j0Var.limit;
        if (i12 - i11 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = j0Var.data;
        int i13 = i11 + 7;
        long j11 = ((((long) bArr[i11]) & 255) << 56) | ((((long) bArr[i11 + 1]) & 255) << 48) | ((((long) bArr[i11 + 2]) & 255) << 40) | ((((long) bArr[i11 + 3]) & 255) << 32) | ((((long) bArr[i11 + 4]) & 255) << 24) | ((((long) bArr[i11 + 5]) & 255) << 16) | ((((long) bArr[i11 + 6]) & 255) << 8);
        int i14 = i11 + 8;
        long j12 = j11 | (((long) bArr[i13]) & 255);
        R1(getSize() - 8);
        if (i14 != i12) {
            j0Var.pos = i14;
            return j12;
        }
        this.head = j0Var.b();
        k0.b(j0Var);
        return j12;
    }

    public final h T1(int byteCount) {
        if (byteCount == 0) {
            return h.f42025e;
        }
        jf0.b.b(getSize(), 0L, byteCount);
        j0 j0Var = this.head;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < byteCount) {
            kotlin.jvm.internal.s.f(j0Var);
            int i14 = j0Var.limit;
            int i15 = j0Var.pos;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            j0Var = j0Var.next;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        j0 j0Var2 = this.head;
        int i16 = 0;
        while (i11 < byteCount) {
            kotlin.jvm.internal.s.f(j0Var2);
            bArr[i16] = j0Var2.data;
            i11 += j0Var2.limit - j0Var2.pos;
            iArr[i16] = Math.min(i11, byteCount);
            iArr[i16 + i13] = j0Var2.pos;
            j0Var2.shared = true;
            i16++;
            j0Var2 = j0Var2.next;
        }
        return new l0(bArr, iArr);
    }

    @Override // jf0.g
    public String U(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j11 = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jS = S((byte) 10, 0L, j11);
        if (jS != -1) {
            return kf0.a.g(this, jS);
        }
        if (j11 < getSize() && E(j11 - 1) == 13 && E(j11) == 10) {
            return kf0.a.g(this, j11);
        }
        e eVar = new e();
        z(eVar, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + eVar.v0().n() + (char) 8230);
    }

    public final j0 U1(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        j0 j0Var = this.head;
        if (j0Var != null) {
            kotlin.jvm.internal.s.f(j0Var);
            j0 j0Var2 = j0Var.prev;
            kotlin.jvm.internal.s.f(j0Var2);
            return (j0Var2.limit + minimumCapacity > 8192 || !j0Var2.owner) ? j0Var2.c(k0.c()) : j0Var2;
        }
        j0 j0VarC = k0.c();
        this.head = j0VarC;
        j0VarC.prev = j0VarC;
        j0VarC.next = j0VarC;
        return j0VarC;
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: V1, reason: merged with bridge method [inline-methods] */
    public e q0(h byteString) {
        kotlin.jvm.internal.s.i(byteString, "byteString");
        byteString.N(this, 0, byteString.F());
        return this;
    }

    @Override // jf0.g
    public long W(h bytes) throws IOException {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return h0(bytes, 0L);
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public e write(byte[] source) {
        kotlin.jvm.internal.s.i(source, "source");
        return write(source, 0, source.length);
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: X1, reason: merged with bridge method [inline-methods] */
    public e write(byte[] source, int offset, int byteCount) {
        kotlin.jvm.internal.s.i(source, "source");
        long j11 = byteCount;
        jf0.b.b(source.length, offset, j11);
        int i11 = byteCount + offset;
        while (offset < i11) {
            j0 j0VarU1 = U1(1);
            int iMin = Math.min(i11 - offset, 8192 - j0VarU1.limit);
            int i12 = offset + iMin;
            kotlin.collections.n.i(source, j0VarU1.data, j0VarU1.limit, offset, i12);
            j0VarU1.limit += iMin;
            offset = i12;
        }
        R1(getSize() + j11);
        return this;
    }

    @Override // jf0.g
    public byte[] Y0() {
        return w0(getSize());
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public e writeByte(int b11) {
        j0 j0VarU1 = U1(1);
        byte[] bArr = j0VarU1.data;
        int i11 = j0VarU1.limit;
        j0VarU1.limit = i11 + 1;
        bArr[i11] = (byte) b11;
        R1(getSize() + 1);
        return this;
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: Z1, reason: merged with bridge method [inline-methods] */
    public e M0(long v11) {
        boolean z11;
        if (v11 == 0) {
            return writeByte(48);
        }
        if (v11 < 0) {
            v11 = -v11;
            if (v11 < 0) {
                return f0("-9223372036854775808");
            }
            z11 = true;
        } else {
            z11 = false;
        }
        int iD = kf0.a.d(v11);
        if (z11) {
            iD++;
        }
        j0 j0VarU1 = U1(iD);
        byte[] bArr = j0VarU1.data;
        int i11 = j0VarU1.limit + iD;
        while (v11 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = kf0.a.e()[(int) (v11 % j11)];
            v11 /= j11;
        }
        if (z11) {
            bArr[i11 - 1] = 45;
        }
        j0VarU1.limit += iD;
        R1(getSize() + ((long) iD));
        return this;
    }

    @Override // jf0.g
    public boolean a1() {
        return this.size == 0;
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: a2, reason: merged with bridge method [inline-methods] */
    public e r1(long v11) {
        if (v11 == 0) {
            return writeByte(48);
        }
        long j11 = (v11 >>> 1) | v11;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j21 = j19 + (j19 >>> 8);
        long j22 = j21 + (j21 >>> 16);
        int i11 = (int) ((((j22 & 63) + ((j22 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        j0 j0VarU1 = U1(i11);
        byte[] bArr = j0VarU1.data;
        int i12 = j0VarU1.limit;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = kf0.a.e()[(int) (15 & v11)];
            v11 >>>= 4;
        }
        j0VarU1.limit += i11;
        R1(getSize() + ((long) i11));
        return this;
    }

    public String b1(long byteCount, Charset charset) throws EOFException {
        kotlin.jvm.internal.s.i(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        int i11 = j0Var.pos;
        if (((long) i11) + byteCount > j0Var.limit) {
            return new String(w0(byteCount), charset);
        }
        int i12 = (int) byteCount;
        String str = new String(j0Var.data, i11, i12, charset);
        int i13 = j0Var.pos + i12;
        j0Var.pos = i13;
        this.size -= byteCount;
        if (i13 == j0Var.limit) {
            this.head = j0Var.b();
            k0.b(j0Var);
        }
        return str;
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: b2, reason: merged with bridge method [inline-methods] */
    public e writeInt(int i11) {
        j0 j0VarU1 = U1(4);
        byte[] bArr = j0VarU1.data;
        int i12 = j0VarU1.limit;
        bArr[i12] = (byte) ((i11 >>> 24) & 255);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & 255);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 3] = (byte) (i11 & 255);
        j0VarU1.limit = i12 + 4;
        R1(getSize() + 4);
        return this;
    }

    @Override // jf0.m0
    public void c0(e source, long byteCount) {
        j0 j0Var;
        kotlin.jvm.internal.s.i(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        jf0.b.b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            j0 j0Var2 = source.head;
            kotlin.jvm.internal.s.f(j0Var2);
            int i11 = j0Var2.limit;
            kotlin.jvm.internal.s.f(source.head);
            if (byteCount < i11 - r1.pos) {
                j0 j0Var3 = this.head;
                if (j0Var3 != null) {
                    kotlin.jvm.internal.s.f(j0Var3);
                    j0Var = j0Var3.prev;
                } else {
                    j0Var = null;
                }
                if (j0Var != null && j0Var.owner) {
                    if ((((long) j0Var.limit) + byteCount) - ((long) (j0Var.shared ? 0 : j0Var.pos)) <= 8192) {
                        j0 j0Var4 = source.head;
                        kotlin.jvm.internal.s.f(j0Var4);
                        j0Var4.f(j0Var, (int) byteCount);
                        source.R1(source.getSize() - byteCount);
                        R1(getSize() + byteCount);
                        return;
                    }
                }
                j0 j0Var5 = source.head;
                kotlin.jvm.internal.s.f(j0Var5);
                source.head = j0Var5.e((int) byteCount);
            }
            j0 j0Var6 = source.head;
            kotlin.jvm.internal.s.f(j0Var6);
            long j11 = j0Var6.limit - j0Var6.pos;
            source.head = j0Var6.b();
            j0 j0Var7 = this.head;
            if (j0Var7 == null) {
                this.head = j0Var6;
                j0Var6.prev = j0Var6;
                j0Var6.next = j0Var6;
            } else {
                kotlin.jvm.internal.s.f(j0Var7);
                j0 j0Var8 = j0Var7.prev;
                kotlin.jvm.internal.s.f(j0Var8);
                j0Var8.c(j0Var6).a();
            }
            source.R1(source.getSize() - j11);
            R1(getSize() + j11);
            byteCount -= j11;
        }
    }

    public String c1() {
        return b1(this.size, x60.d.UTF_8);
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public e writeShort(int s11) {
        j0 j0VarU1 = U1(2);
        byte[] bArr = j0VarU1.data;
        int i11 = j0VarU1.limit;
        bArr[i11] = (byte) ((s11 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (s11 & 255);
        j0VarU1.limit = i11 + 2;
        R1(getSize() + 2);
        return this;
    }

    public int d1() throws EOFException {
        int i11;
        int i12;
        int i13;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bE = E(0L);
        if ((bE & 128) == 0) {
            i11 = bE & 127;
            i13 = 0;
            i12 = 1;
        } else if ((bE & 224) == 192) {
            i11 = bE & 31;
            i12 = 2;
            i13 = 128;
        } else if ((bE & 240) == 224) {
            i11 = bE & 15;
            i12 = 3;
            i13 = 2048;
        } else {
            if ((bE & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i11 = bE & 7;
            i12 = 4;
            i13 = WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        long j11 = i12;
        if (getSize() < j11) {
            throw new EOFException("size < " + i12 + ": " + getSize() + " (to read code point prefixed 0x" + jf0.b.i(bE) + ')');
        }
        for (int i14 = 1; i14 < i12; i14++) {
            long j12 = i14;
            byte bE2 = E(j12);
            if ((bE2 & 192) != 128) {
                skip(j12);
                return 65533;
            }
            i11 = (i11 << 6) | (bE2 & 63);
        }
        skip(j11);
        if (i11 > 1114111) {
            return 65533;
        }
        if ((55296 > i11 || i11 >= 57344) && i11 >= i13) {
            return i11;
        }
        return 65533;
    }

    public e d2(String string, int beginIndex, int endIndex, Charset charset) {
        kotlin.jvm.internal.s.i(string, "string");
        kotlin.jvm.internal.s.i(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.s.e(charset, x60.d.UTF_8)) {
            return l0(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.jvm.internal.s.h(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    public final void e() throws EOFException {
        skip(getSize());
    }

    public e e2(String string, Charset charset) {
        kotlin.jvm.internal.s.i(string, "string");
        kotlin.jvm.internal.s.i(charset, "charset");
        return d2(string, 0, string.length(), charset);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        if (getSize() != eVar.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        j0 j0Var2 = eVar.head;
        kotlin.jvm.internal.s.f(j0Var2);
        int i11 = j0Var.pos;
        int i12 = j0Var2.pos;
        long j11 = 0;
        while (j11 < getSize()) {
            long jMin = Math.min(j0Var.limit - i11, j0Var2.limit - i12);
            long j12 = 0;
            while (j12 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (j0Var.data[i11] != j0Var2.data[i12]) {
                    return false;
                }
                j12++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == j0Var.limit) {
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                i11 = j0Var.pos;
            }
            if (i12 == j0Var2.limit) {
                j0Var2 = j0Var2.next;
                kotlin.jvm.internal.s.f(j0Var2);
                i12 = j0Var2.pos;
            }
            j11 += jMin;
        }
        return true;
    }

    public final e f2(OutputStream out, long byteCount) throws IOException {
        kotlin.jvm.internal.s.i(out, "out");
        jf0.b.b(this.size, 0L, byteCount);
        j0 j0Var = this.head;
        long j11 = byteCount;
        while (j11 > 0) {
            kotlin.jvm.internal.s.f(j0Var);
            int iMin = (int) Math.min(j11, j0Var.limit - j0Var.pos);
            out.write(j0Var.data, j0Var.pos, iMin);
            int i11 = j0Var.pos + iMin;
            j0Var.pos = i11;
            long j12 = iMin;
            this.size -= j12;
            j11 -= j12;
            if (i11 == j0Var.limit) {
                j0 j0VarB = j0Var.b();
                this.head = j0VarB;
                k0.b(j0Var);
                j0Var = j0VarB;
            }
        }
        return this;
    }

    public long h0(h bytes, long fromIndex) throws IOException {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return F1(bytes, fromIndex, Long.MAX_VALUE);
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: h2, reason: merged with bridge method [inline-methods] */
    public e f0(String string) {
        kotlin.jvm.internal.s.i(string, "string");
        return l0(string, 0, string.length());
    }

    public int hashCode() {
        j0 j0Var = this.head;
        if (j0Var == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = j0Var.limit;
            for (int i13 = j0Var.pos; i13 < i12; i13++) {
                i11 = (i11 * 31) + j0Var.data[i13];
            }
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
        } while (j0Var != this.head);
        return i11;
    }

    public long i0(h targetBytes, long fromIndex) {
        int i11;
        int i12;
        kotlin.jvm.internal.s.i(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        j0 j0Var = this.head;
        if (j0Var == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                j0Var = j0Var.prev;
                kotlin.jvm.internal.s.f(j0Var);
                size -= (long) (j0Var.limit - j0Var.pos);
            }
            if (targetBytes.F() == 2) {
                byte bI = targetBytes.i(0);
                byte bI2 = targetBytes.i(1);
                while (size < getSize()) {
                    byte[] bArr = j0Var.data;
                    i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
                    int i13 = j0Var.limit;
                    while (i11 < i13) {
                        byte b11 = bArr[i11];
                        if (b11 == bI || b11 == bI2) {
                            i12 = j0Var.pos;
                        } else {
                            i11++;
                        }
                    }
                    size += (long) (j0Var.limit - j0Var.pos);
                    j0Var = j0Var.next;
                    kotlin.jvm.internal.s.f(j0Var);
                    fromIndex = size;
                }
            } else {
                byte[] bArrR = targetBytes.r();
                while (size < getSize()) {
                    byte[] bArr2 = j0Var.data;
                    i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
                    int i14 = j0Var.limit;
                    while (i11 < i14) {
                        byte b12 = bArr2[i11];
                        for (byte b13 : bArrR) {
                            if (b12 == b13) {
                                i12 = j0Var.pos;
                            }
                        }
                        i11++;
                    }
                    size += (long) (j0Var.limit - j0Var.pos);
                    j0Var = j0Var.next;
                    kotlin.jvm.internal.s.f(j0Var);
                    fromIndex = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (j0Var.limit - j0Var.pos)) + size;
            if (j11 > fromIndex) {
                break;
            }
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            size = j11;
        }
        if (targetBytes.F() == 2) {
            byte bI3 = targetBytes.i(0);
            byte bI4 = targetBytes.i(1);
            while (size < getSize()) {
                byte[] bArr3 = j0Var.data;
                i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
                int i15 = j0Var.limit;
                while (i11 < i15) {
                    byte b14 = bArr3[i11];
                    if (b14 == bI3 || b14 == bI4) {
                        i12 = j0Var.pos;
                    } else {
                        i11++;
                    }
                }
                size += (long) (j0Var.limit - j0Var.pos);
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                fromIndex = size;
            }
        } else {
            byte[] bArrR2 = targetBytes.r();
            while (size < getSize()) {
                byte[] bArr4 = j0Var.data;
                i11 = (int) ((((long) j0Var.pos) + fromIndex) - size);
                int i16 = j0Var.limit;
                while (i11 < i16) {
                    byte b15 = bArr4[i11];
                    for (byte b16 : bArrR2) {
                        if (b15 == b16) {
                            i12 = j0Var.pos;
                        }
                    }
                    i11++;
                }
                size += (long) (j0Var.limit - j0Var.pos);
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                fromIndex = size;
            }
        }
        return -1L;
        return ((long) (i11 - i12)) + size;
    }

    @Override // jf0.f
    /* JADX INFO: renamed from: i2, reason: merged with bridge method [inline-methods] */
    public e l0(String string, int beginIndex, int endIndex) {
        char cCharAt;
        kotlin.jvm.internal.s.i(string, "string");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        while (beginIndex < endIndex) {
            char cCharAt2 = string.charAt(beginIndex);
            if (cCharAt2 < 128) {
                j0 j0VarU1 = U1(1);
                byte[] bArr = j0VarU1.data;
                int i11 = j0VarU1.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i11);
                int i12 = beginIndex + 1;
                bArr[beginIndex + i11] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i12;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i12 = beginIndex + 1;
                    bArr[beginIndex + i11] = (byte) cCharAt;
                }
                int i13 = j0VarU1.limit;
                int i14 = (i11 + beginIndex) - i13;
                j0VarU1.limit = i13 + i14;
                R1(getSize() + ((long) i14));
            } else {
                if (cCharAt2 < 2048) {
                    j0 j0VarU12 = U1(2);
                    byte[] bArr2 = j0VarU12.data;
                    int i15 = j0VarU12.limit;
                    bArr2[i15] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    j0VarU12.limit = i15 + 2;
                    R1(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    j0 j0VarU13 = U1(3);
                    byte[] bArr3 = j0VarU13.data;
                    int i16 = j0VarU13.limit;
                    bArr3[i16] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i16 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i16 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    j0VarU13.limit = i16 + 3;
                    R1(getSize() + 3);
                } else {
                    int i17 = beginIndex + 1;
                    char cCharAt3 = i17 < endIndex ? string.charAt(i17) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        beginIndex = i17;
                    } else {
                        int i18 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + WXMediaMessage.THUMB_LENGTH_LIMIT;
                        j0 j0VarU14 = U1(4);
                        byte[] bArr4 = j0VarU14.data;
                        int i19 = j0VarU14.limit;
                        bArr4[i19] = (byte) ((i18 >> 18) | 240);
                        bArr4[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                        bArr4[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                        bArr4[i19 + 3] = (byte) ((i18 & 63) | 128);
                        j0VarU14.limit = i19 + 4;
                        R1(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public e j2(int codePoint) {
        if (codePoint < 128) {
            writeByte(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            j0 j0VarU1 = U1(2);
            byte[] bArr = j0VarU1.data;
            int i11 = j0VarU1.limit;
            bArr[i11] = (byte) ((codePoint >> 6) | 192);
            bArr[i11 + 1] = (byte) ((codePoint & 63) | 128);
            j0VarU1.limit = i11 + 2;
            R1(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            writeByte(63);
            return this;
        }
        if (codePoint < 65536) {
            j0 j0VarU12 = U1(3);
            byte[] bArr2 = j0VarU12.data;
            int i12 = j0VarU12.limit;
            bArr2[i12] = (byte) ((codePoint >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((codePoint & 63) | 128);
            j0VarU12.limit = i12 + 3;
            R1(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + jf0.b.j(codePoint));
        }
        j0 j0VarU13 = U1(4);
        byte[] bArr3 = j0VarU13.data;
        int i13 = j0VarU13.limit;
        bArr3[i13] = (byte) ((codePoint >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((codePoint & 63) | 128);
        j0VarU13.limit = i13 + 4;
        R1(getSize() + 4);
        return this;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return u();
    }

    public boolean n0(long offset, h bytes, int bytesOffset, int byteCount) {
        kotlin.jvm.internal.s.i(bytes, "bytes");
        return byteCount >= 0 && offset >= 0 && ((long) byteCount) + offset <= getSize() && bytesOffset >= 0 && bytesOffset + byteCount <= bytes.F() && (byteCount == 0 || kf0.a.b(this, bytes, offset, offset + 1, bytesOffset, byteCount) != -1);
    }

    @Override // jf0.n0
    /* JADX INFO: renamed from: o */
    public o0 getF41998a() {
        return o0.f42079e;
    }

    @Override // jf0.g
    public String o1(Charset charset) {
        kotlin.jvm.internal.s.i(charset, "charset");
        return b1(this.size, charset);
    }

    @Override // jf0.g
    public g peek() {
        return z.c(new g0(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        j0 j0Var = this.head;
        if (j0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), j0Var.limit - j0Var.pos);
        sink.put(j0Var.data, j0Var.pos, iMin);
        int i11 = j0Var.pos + iMin;
        j0Var.pos = i11;
        this.size -= (long) iMin;
        if (i11 == j0Var.limit) {
            this.head = j0Var.b();
            k0.b(j0Var);
        }
        return iMin;
    }

    @Override // jf0.g
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        int i11 = j0Var.pos;
        int i12 = j0Var.limit;
        int i13 = i11 + 1;
        byte b11 = j0Var.data[i11];
        R1(getSize() - 1);
        if (i13 != i12) {
            j0Var.pos = i13;
            return b11;
        }
        this.head = j0Var.b();
        k0.b(j0Var);
        return b11;
    }

    @Override // jf0.g
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        int i11 = j0Var.pos;
        int i12 = j0Var.limit;
        if (i12 - i11 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = j0Var.data;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 2] & 255) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & 255) | i14;
        R1(getSize() - 4);
        if (i15 != i12) {
            j0Var.pos = i15;
            return i16;
        }
        this.head = j0Var.b();
        k0.b(j0Var);
        return i16;
    }

    @Override // jf0.g
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        int i11 = j0Var.pos;
        int i12 = j0Var.limit;
        if (i12 - i11 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = j0Var.data;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & 255) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & 255) | i14;
        R1(getSize() - 2);
        if (i15 == i12) {
            this.head = j0Var.b();
            k0.b(j0Var);
        } else {
            j0Var.pos = i15;
        }
        return (short) i16;
    }

    @Override // jf0.g
    public boolean request(long byteCount) {
        return this.size >= byteCount;
    }

    public final long s() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        j0 j0Var2 = j0Var.prev;
        kotlin.jvm.internal.s.f(j0Var2);
        int i11 = j0Var2.limit;
        return (i11 >= 8192 || !j0Var2.owner) ? size : size - ((long) (i11 - j0Var2.pos));
    }

    @Override // jf0.g
    public String s0() throws EOFException {
        return U(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // jf0.g
    public void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            j0 j0Var = this.head;
            if (j0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, j0Var.limit - j0Var.pos);
            long j11 = iMin;
            R1(getSize() - j11);
            byteCount -= j11;
            int i11 = j0Var.pos + iMin;
            j0Var.pos = i11;
            if (i11 == j0Var.limit) {
                this.head = j0Var.b();
                k0.b(j0Var);
            }
        }
    }

    public String toString() {
        return S1().toString();
    }

    public final e u() {
        e eVar = new e();
        if (getSize() == 0) {
            return eVar;
        }
        j0 j0Var = this.head;
        kotlin.jvm.internal.s.f(j0Var);
        j0 j0VarD = j0Var.d();
        eVar.head = j0VarD;
        j0VarD.prev = j0VarD;
        j0VarD.next = j0VarD;
        for (j0 j0Var2 = j0Var.next; j0Var2 != j0Var; j0Var2 = j0Var2.next) {
            j0 j0Var3 = j0VarD.prev;
            kotlin.jvm.internal.s.f(j0Var3);
            kotlin.jvm.internal.s.f(j0Var2);
            j0Var3.c(j0Var2.d());
        }
        eVar.R1(getSize());
        return eVar;
    }

    @Override // jf0.g
    public long u0(h targetBytes) {
        kotlin.jvm.internal.s.i(targetBytes, "targetBytes");
        return i0(targetBytes, 0L);
    }

    public h v0() {
        return Q0(getSize());
    }

    @Override // jf0.g
    public byte[] w0(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        C0(bArr);
        return bArr;
    }

    @Override // jf0.g
    public long w1(m0 sink) throws IOException {
        kotlin.jvm.internal.s.i(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.c0(this, size);
        }
        return size;
    }

    @Override // jf0.g
    public int x1() throws EOFException {
        return jf0.b.f(readInt());
    }

    public final e z(e out, long offset, long byteCount) {
        kotlin.jvm.internal.s.i(out, "out");
        long j11 = offset;
        jf0.b.b(getSize(), j11, byteCount);
        if (byteCount != 0) {
            out.R1(out.getSize() + byteCount);
            j0 j0Var = this.head;
            while (true) {
                kotlin.jvm.internal.s.f(j0Var);
                int i11 = j0Var.limit;
                int i12 = j0Var.pos;
                if (j11 < i11 - i12) {
                    break;
                }
                j11 -= (long) (i11 - i12);
                j0Var = j0Var.next;
            }
            j0 j0Var2 = j0Var;
            long j12 = byteCount;
            while (j12 > 0) {
                kotlin.jvm.internal.s.f(j0Var2);
                j0 j0VarD = j0Var2.d();
                int i13 = j0VarD.pos + ((int) j11);
                j0VarD.pos = i13;
                j0VarD.limit = Math.min(i13 + ((int) j12), j0VarD.limit);
                j0 j0Var3 = out.head;
                if (j0Var3 == null) {
                    j0VarD.prev = j0VarD;
                    j0VarD.next = j0VarD;
                    out.head = j0VarD;
                } else {
                    kotlin.jvm.internal.s.f(j0Var3);
                    j0 j0Var4 = j0Var3.prev;
                    kotlin.jvm.internal.s.f(j0Var4);
                    j0Var4.c(j0VarD);
                }
                j12 -= (long) (j0VarD.limit - j0VarD.pos);
                j0Var2 = j0Var2.next;
                j11 = 0;
            }
        }
        return this;
    }

    /* JADX INFO: compiled from: Buffer.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"jf0/e$b", "Ljava/io/InputStream;", "", "read", "()I", "", "sink", "offset", "byteCount", "([BII)I", "available", "Ll30/j0;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(e.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (e.this.getSize() > 0) {
                return e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            kotlin.jvm.internal.s.i(sink, "sink");
            return e.this.read(sink, offset, byteCount);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        kotlin.jvm.internal.s.i(source, "source");
        int iRemaining = source.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            j0 j0VarU1 = U1(1);
            int iMin = Math.min(i11, 8192 - j0VarU1.limit);
            source.get(j0VarU1.data, j0VarU1.limit, iMin);
            i11 -= iMin;
            j0VarU1.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int offset, int byteCount) {
        kotlin.jvm.internal.s.i(sink, "sink");
        jf0.b.b(sink.length, offset, byteCount);
        j0 j0Var = this.head;
        if (j0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, j0Var.limit - j0Var.pos);
        byte[] bArr = j0Var.data;
        int i11 = j0Var.pos;
        kotlin.collections.n.i(bArr, sink, offset, i11, i11 + iMin);
        j0Var.pos += iMin;
        R1(getSize() - ((long) iMin));
        if (j0Var.pos == j0Var.limit) {
            this.head = j0Var.b();
            k0.b(j0Var);
        }
        return iMin;
    }

    @Override // jf0.g
    public e H() {
        return this;
    }

    @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // jf0.f, jf0.m0, java.io.Flushable
    public void flush() {
    }

    @Override // jf0.g, jf0.f
    public e j() {
        return this;
    }
}
