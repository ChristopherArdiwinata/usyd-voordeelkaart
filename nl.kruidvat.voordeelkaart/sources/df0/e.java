package df0;

import com.adyen.threeds2.R;
import df0.g;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 Ã\u00012\u00020\u0001:\u0004V\\bhB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0000¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001aH\u0000¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00122\u0006\u0010-\u001a\u00020)¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u00108J)\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)2\b\u0010>\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b?\u0010@J#\u0010D\u001a\u00020\u00122\b\b\u0002\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u001a¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0000¢\u0006\u0004\bI\u00108J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bO\u0010PJ/\u0010S\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010R\u001a\u00020Q2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\bU\u0010,R\u001a\u0010Z\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010`\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010v\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010m\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\u0016\u0010x\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010WR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0016\u0010\u0082\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0088\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001d\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009e\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0006\b\u009b\u0001\u0010\u0098\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010£\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b \u0001\u0010\u0088\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R*\u0010¦\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0088\u0001\u001a\u0006\b¥\u0001\u0010¢\u0001R*\u0010©\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0088\u0001\u001a\u0006\b¨\u0001\u0010¢\u0001R*\u0010¬\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0088\u0001\u001a\u0006\b«\u0001\u0010¢\u0001R \u0010²\u0001\u001a\u00030\u00ad\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u0010¸\u0001\u001a\u00030³\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R!\u0010¾\u0001\u001a\u00070¹\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ä\u0001"}, d2 = {"Ldf0/e;", "Ljava/io/Closeable;", "Ldf0/e$a;", "builder", "<init>", "(Ldf0/e$a;)V", "", "associatedStreamId", "", "Ldf0/b;", "requestHeaders", "", "out", "Ldf0/h;", "S1", "(ILjava/util/List;Z)Ldf0/h;", "Ljava/io/IOException;", "e", "Ll30/j0;", "r0", "(Ljava/io/IOException;)V", "id", "X0", "(I)Ldf0/h;", "streamId", "Z1", "", "read", "g2", "(J)V", "T1", "(Ljava/util/List;Z)Ldf0/h;", "outFinished", "alternating", "i2", "(IZLjava/util/List;)V", "Ljf0/e;", "buffer", "byteCount", "h2", "(IZLjf0/e;J)V", "Ldf0/a;", "errorCode", "l2", "(ILdf0/a;)V", "statusCode", "k2", "unacknowledgedBytesRead", "m2", "(IJ)V", "reply", "payload1", "payload2", "j2", "(ZII)V", "flush", "()V", "d2", "(Ldf0/a;)V", "close", "connectionCode", "streamCode", "cause", "p0", "(Ldf0/a;Ldf0/a;Ljava/io/IOException;)V", "sendConnectionPreface", "Lze0/e;", "taskRunner", "e2", "(ZLze0/e;)V", "nowNs", "R1", "(J)Z", "a2", "Y1", "(I)Z", "W1", "(ILjava/util/List;)V", "inFinished", "V1", "(ILjava/util/List;Z)V", "Ljf0/g;", "source", "U1", "(ILjf0/g;IZ)V", "X1", "a", "Z", "v0", "()Z", "client", "Ldf0/e$c;", "b", "Ldf0/e$c;", "D0", "()Ldf0/e$c;", "listener", "", "c", "Ljava/util/Map;", "b1", "()Ljava/util/Map;", "streams", "", "d", "Ljava/lang/String;", "A0", "()Ljava/lang/String;", "connectionName", "I", "C0", "()I", "b2", "(I)V", "lastGoodStreamId", "f", "P0", "setNextStreamId$okhttp", "nextStreamId", "g", "isShutdown", "h", "Lze0/e;", "Lze0/d;", "i", "Lze0/d;", "writerQueue", "j", "pushQueue", "k", "settingsListenerQueue", "Ldf0/k;", "l", "Ldf0/k;", "pushObserver", "m", "J", "intervalPingsSent", "n", "intervalPongsReceived", "o", "degradedPingsSent", "p", "degradedPongsReceived", "q", "awaitPongsReceived", "r", "degradedPongDeadlineNs", "Ldf0/l;", "x", "Ldf0/l;", "T0", "()Ldf0/l;", "okHttpSettings", "y", "W0", "c2", "(Ldf0/l;)V", "peerSettings", "<set-?>", "A", "getReadBytesTotal", "()J", "readBytesTotal", "B", "getReadBytesAcknowledged", "readBytesAcknowledged", "C", "getWriteBytesTotal", "writeBytesTotal", m20.a.f49006c, "c1", "writeBytesMaximum", "Ljava/net/Socket;", "E", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "socket", "Ldf0/i;", "F", "Ldf0/i;", "d1", "()Ldf0/i;", "writer", "Ldf0/e$d;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Ldf0/e$d;", "getReaderRunnable", "()Ldf0/e$d;", "readerRunnable", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Ljava/util/Set;", "currentPushRequests", "M", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements Closeable {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final df0.l N;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Socket socket;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final df0.i writer;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final d readerRunnable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final Set<Integer> currentPushRequests;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c listener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, df0.h> streams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String connectionName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int lastGoodStreamId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int nextStreamId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isShutdown;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ze0.e taskRunner;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ze0.d writerQueue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ze0.d pushQueue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ze0.d settingsListenerQueue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final df0.k pushObserver;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long intervalPingsSent;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long intervalPongsReceived;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long degradedPingsSent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long degradedPongsReceived;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long awaitPongsReceived;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long degradedPongDeadlineNs;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final df0.l okHttpSettings;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private df0.l peerSettings;

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00100\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010=\u001a\u0004\b+\u0010>\"\u0004\b?\u0010@R\"\u0010F\u001a\u00020A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010B\u001a\u0004\b7\u0010C\"\u0004\bD\u0010ER\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010G\u001a\u0004\b1\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Ldf0/e$a;", "", "", "client", "Lze0/e;", "taskRunner", "<init>", "(ZLze0/e;)V", "Ljava/net/Socket;", "socket", "", "peerName", "Ljf0/g;", "source", "Ljf0/f;", "sink", "q", "(Ljava/net/Socket;Ljava/lang/String;Ljf0/g;Ljf0/f;)Ldf0/e$a;", "Ldf0/e$c;", "listener", "k", "(Ldf0/e$c;)Ldf0/e$a;", "", "pingIntervalMillis", "l", "(I)Ldf0/e$a;", "Ldf0/e;", "a", "()Ldf0/e;", "Z", "b", "()Z", "setClient$okhttp", "(Z)V", "Lze0/e;", "j", "()Lze0/e;", "c", "Ljava/net/Socket;", "h", "()Ljava/net/Socket;", "o", "(Ljava/net/Socket;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "connectionName", "e", "Ljf0/g;", "i", "()Ljf0/g;", "p", "(Ljf0/g;)V", "f", "Ljf0/f;", "g", "()Ljf0/f;", "n", "(Ljf0/f;)V", "Ldf0/e$c;", "()Ldf0/e$c;", "setListener$okhttp", "(Ldf0/e$c;)V", "Ldf0/k;", "Ldf0/k;", "()Ldf0/k;", "setPushObserver$okhttp", "(Ldf0/k;)V", "pushObserver", "I", "()I", "setPingIntervalMillis$okhttp", "(I)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean client;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final ze0.e taskRunner;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public Socket socket;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public String connectionName;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public jf0.g source;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public jf0.f sink;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private c listener;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private df0.k pushObserver;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private int pingIntervalMillis;

        public a(boolean z11, ze0.e taskRunner) {
            s.i(taskRunner, "taskRunner");
            this.client = z11;
            this.taskRunner = taskRunner;
            this.listener = c.f24151b;
            this.pushObserver = df0.k.f24253b;
        }

        public final e a() {
            return new e(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClient() {
            return this.client;
        }

        public final String c() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            s.y("connectionName");
            return null;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPingIntervalMillis() {
            return this.pingIntervalMillis;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final df0.k getPushObserver() {
            return this.pushObserver;
        }

        public final jf0.f g() {
            jf0.f fVar = this.sink;
            if (fVar != null) {
                return fVar;
            }
            s.y("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            s.y("socket");
            return null;
        }

        public final jf0.g i() {
            jf0.g gVar = this.source;
            if (gVar != null) {
                return gVar;
            }
            s.y("source");
            return null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ze0.e getTaskRunner() {
            return this.taskRunner;
        }

        public final a k(c listener) {
            s.i(listener, "listener");
            this.listener = listener;
            return this;
        }

        public final a l(int pingIntervalMillis) {
            this.pingIntervalMillis = pingIntervalMillis;
            return this;
        }

        public final void m(String str) {
            s.i(str, "<set-?>");
            this.connectionName = str;
        }

        public final void n(jf0.f fVar) {
            s.i(fVar, "<set-?>");
            this.sink = fVar;
        }

        public final void o(Socket socket) {
            s.i(socket, "<set-?>");
            this.socket = socket;
        }

        public final void p(jf0.g gVar) {
            s.i(gVar, "<set-?>");
            this.source = gVar;
        }

        public final a q(Socket socket, String peerName, jf0.g source, jf0.f sink) throws IOException {
            String str;
            s.i(socket, "socket");
            s.i(peerName, "peerName");
            s.i(source, "source");
            s.i(sink, "sink");
            o(socket);
            if (this.client) {
                str = we0.d.f84116i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m(str);
            p(source);
            n(sink);
            return this;
        }
    }

    /* JADX INFO: renamed from: df0.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Ldf0/e$b;", "", "<init>", "()V", "Ldf0/l;", "DEFAULT_SETTINGS", "Ldf0/l;", "a", "()Ldf0/l;", "", "AWAIT_PING", "I", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final df0.l a() {
            return e.N;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ldf0/e$c;", "", "<init>", "()V", "Ldf0/h;", "stream", "Ll30/j0;", "c", "(Ldf0/h;)V", "Ldf0/e;", "connection", "Ldf0/l;", "settings", "b", "(Ldf0/e;Ldf0/l;)V", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f24151b = new a();

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"df0/e$c$a", "Ldf0/e$c;", "Ldf0/h;", "stream", "Ll30/j0;", "c", "(Ldf0/h;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends c {
            a() {
            }

            @Override // df0.e.c
            public void c(df0.h stream) throws IOException {
                s.i(stream, "stream");
                stream.d(df0.a.REFUSED_STREAM, null);
            }
        }

        public void b(e connection, df0.l settings) {
            s.i(connection, "connection");
            s.i(settings, "settings");
        }

        public abstract void c(df0.h stream) throws IOException;
    }

    /* JADX INFO: renamed from: df0.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0336e extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24165f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ jf0.e f24166g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f24167h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f24168i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0336e(String str, boolean z11, e eVar, int i11, jf0.e eVar2, int i12, boolean z12) {
            super(str, z11);
            this.f24164e = eVar;
            this.f24165f = i11;
            this.f24166g = eVar2;
            this.f24167h = i12;
            this.f24168i = z12;
        }

        @Override // ze0.a
        public long f() {
            try {
                boolean zD = this.f24164e.pushObserver.d(this.f24165f, this.f24166g, this.f24167h, this.f24168i);
                if (zD) {
                    this.f24164e.getWriter().z(this.f24165f, df0.a.CANCEL);
                }
                if (!zD && !this.f24168i) {
                    return -1L;
                }
                synchronized (this.f24164e) {
                    this.f24164e.currentPushRequests.remove(Integer.valueOf(this.f24165f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f24171g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f24172h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z11, e eVar, int i11, List list, boolean z12) {
            super(str, z11);
            this.f24169e = eVar;
            this.f24170f = i11;
            this.f24171g = list;
            this.f24172h = z12;
        }

        @Override // ze0.a
        public long f() {
            boolean zC = this.f24169e.pushObserver.c(this.f24170f, this.f24171g, this.f24172h);
            if (zC) {
                try {
                    this.f24169e.getWriter().z(this.f24170f, df0.a.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zC && !this.f24172h) {
                return -1L;
            }
            synchronized (this.f24169e) {
                this.f24169e.currentPushRequests.remove(Integer.valueOf(this.f24170f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24173e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24174f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f24175g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z11, e eVar, int i11, List list) {
            super(str, z11);
            this.f24173e = eVar;
            this.f24174f = i11;
            this.f24175g = list;
        }

        @Override // ze0.a
        public long f() {
            if (!this.f24173e.pushObserver.b(this.f24174f, this.f24175g)) {
                return -1L;
            }
            try {
                this.f24173e.getWriter().z(this.f24174f, df0.a.CANCEL);
                synchronized (this.f24173e) {
                    this.f24173e.currentPushRequests.remove(Integer.valueOf(this.f24174f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24176e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24177f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ df0.a f24178g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z11, e eVar, int i11, df0.a aVar) {
            super(str, z11);
            this.f24176e = eVar;
            this.f24177f = i11;
            this.f24178g = aVar;
        }

        @Override // ze0.a
        public long f() {
            this.f24176e.pushObserver.a(this.f24177f, this.f24178g);
            synchronized (this.f24176e) {
                this.f24176e.currentPushRequests.remove(Integer.valueOf(this.f24177f));
                j0 j0Var = j0.f45804a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24179e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z11, e eVar) {
            super(str, z11);
            this.f24179e = eVar;
        }

        @Override // ze0.a
        public long f() {
            this.f24179e.j2(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"df0/e$j", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f24181f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, e eVar, long j11) {
            super(str, false, 2, null);
            this.f24180e = eVar;
            this.f24181f = j11;
        }

        @Override // ze0.a
        public long f() {
            boolean z11;
            synchronized (this.f24180e) {
                if (this.f24180e.intervalPongsReceived < this.f24180e.intervalPingsSent) {
                    z11 = true;
                } else {
                    this.f24180e.intervalPingsSent++;
                    z11 = false;
                }
            }
            if (z11) {
                this.f24180e.r0(null);
                return -1L;
            }
            this.f24180e.j2(false, 1, 0);
            return this.f24181f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ df0.a f24184g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z11, e eVar, int i11, df0.a aVar) {
            super(str, z11);
            this.f24182e = eVar;
            this.f24183f = i11;
            this.f24184g = aVar;
        }

        @Override // ze0.a
        public long f() {
            try {
                this.f24182e.k2(this.f24183f, this.f24184g);
                return -1L;
            } catch (IOException e11) {
                this.f24182e.r0(e11);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l extends ze0.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f24185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f24186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f24187g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z11, e eVar, int i11, long j11) {
            super(str, z11);
            this.f24185e = eVar;
            this.f24186f = i11;
            this.f24187g = j11;
        }

        @Override // ze0.a
        public long f() {
            try {
                this.f24185e.getWriter().l(this.f24186f, this.f24187g);
                return -1L;
            } catch (IOException e11) {
                this.f24185e.r0(e11);
                return -1L;
            }
        }
    }

    static {
        df0.l lVar = new df0.l();
        lVar.h(7, 65535);
        lVar.h(5, 16384);
        N = lVar;
    }

    public e(a builder) {
        s.i(builder, "builder");
        boolean client = builder.getClient();
        this.client = client;
        this.listener = builder.getListener();
        this.streams = new LinkedHashMap();
        String strC = builder.c();
        this.connectionName = strC;
        this.nextStreamId = builder.getClient() ? 3 : 2;
        ze0.e taskRunner = builder.getTaskRunner();
        this.taskRunner = taskRunner;
        ze0.d dVarI = taskRunner.i();
        this.writerQueue = dVarI;
        this.pushQueue = taskRunner.i();
        this.settingsListenerQueue = taskRunner.i();
        this.pushObserver = builder.getPushObserver();
        df0.l lVar = new df0.l();
        if (builder.getClient()) {
            lVar.h(7, 16777216);
        }
        this.okHttpSettings = lVar;
        this.peerSettings = N;
        this.writeBytesMaximum = r2.c();
        this.socket = builder.h();
        this.writer = new df0.i(builder.g(), client);
        this.readerRunnable = new d(this, new df0.g(builder.i(), client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    private final df0.h S1(int associatedStreamId, List<b> requestHeaders, boolean out) throws Throwable {
        Throwable th2;
        boolean z11 = !out;
        synchronized (this.writer) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.nextStreamId > 1073741823) {
                                try {
                                    d2(df0.a.REFUSED_STREAM);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                }
                            }
                            try {
                                if (this.isShutdown) {
                                    throw new ConnectionShutdownException();
                                }
                                int i11 = this.nextStreamId;
                                this.nextStreamId = i11 + 2;
                                df0.h hVar = new df0.h(i11, this, z11, false, null);
                                boolean z12 = !out || this.writeBytesTotal >= this.writeBytesMaximum || hVar.getWriteBytesTotal() >= hVar.getWriteBytesMaximum();
                                if (hVar.u()) {
                                    this.streams.put(Integer.valueOf(i11), hVar);
                                }
                                j0 j0Var = j0.f45804a;
                                if (associatedStreamId == 0) {
                                    this.writer.s(z11, i11, requestHeaders);
                                } else {
                                    if (this.client) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.writer.u(associatedStreamId, i11, requestHeaders);
                                }
                                if (z12) {
                                    this.writer.flush();
                                }
                                return hVar;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    public static /* synthetic */ void f2(e eVar, boolean z11, ze0.e eVar2, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            eVar2 = ze0.e.f93355i;
        }
        eVar.e2(z11, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(IOException e11) {
        df0.a aVar = df0.a.PROTOCOL_ERROR;
        p0(aVar, aVar, e11);
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final String getConnectionName() {
        return this.connectionName;
    }

    /* JADX INFO: renamed from: C0, reason: from getter */
    public final int getLastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final c getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final int getNextStreamId() {
        return this.nextStreamId;
    }

    public final synchronized boolean R1(long nowNs) {
        if (this.isShutdown) {
            return false;
        }
        if (this.degradedPongsReceived < this.degradedPingsSent) {
            if (nowNs >= this.degradedPongDeadlineNs) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T0, reason: from getter */
    public final df0.l getOkHttpSettings() {
        return this.okHttpSettings;
    }

    public final df0.h T1(List<b> requestHeaders, boolean out) throws IOException {
        s.i(requestHeaders, "requestHeaders");
        return S1(0, requestHeaders, out);
    }

    public final void U1(int streamId, jf0.g source, int byteCount, boolean inFinished) throws IOException {
        s.i(source, "source");
        jf0.e eVar = new jf0.e();
        long j11 = byteCount;
        source.K0(j11);
        source.H1(eVar, j11);
        this.pushQueue.i(new C0336e(this.connectionName + '[' + streamId + "] onData", true, this, streamId, eVar, byteCount, inFinished), 0L);
    }

    public final void V1(int streamId, List<b> requestHeaders, boolean inFinished) {
        s.i(requestHeaders, "requestHeaders");
        this.pushQueue.i(new f(this.connectionName + '[' + streamId + "] onHeaders", true, this, streamId, requestHeaders, inFinished), 0L);
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final df0.l getPeerSettings() {
        return this.peerSettings;
    }

    public final void W1(int streamId, List<b> requestHeaders) throws Throwable {
        Throwable th2;
        s.i(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.currentPushRequests.contains(Integer.valueOf(streamId))) {
                    this.currentPushRequests.add(Integer.valueOf(streamId));
                    this.pushQueue.i(new g(this.connectionName + '[' + streamId + "] onRequest", true, this, streamId, requestHeaders), 0L);
                    return;
                }
                try {
                    l2(streamId, df0.a.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
            throw th2;
        }
    }

    public final synchronized df0.h X0(int id2) {
        return this.streams.get(Integer.valueOf(id2));
    }

    public final void X1(int streamId, df0.a errorCode) {
        s.i(errorCode, "errorCode");
        this.pushQueue.i(new h(this.connectionName + '[' + streamId + "] onReset", true, this, streamId, errorCode), 0L);
    }

    public final boolean Y1(int streamId) {
        return streamId != 0 && (streamId & 1) == 0;
    }

    public final synchronized df0.h Z1(int streamId) {
        df0.h hVarRemove;
        hVarRemove = this.streams.remove(Integer.valueOf(streamId));
        s.g(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return hVarRemove;
    }

    public final void a2() {
        synchronized (this) {
            long j11 = this.degradedPongsReceived;
            long j12 = this.degradedPingsSent;
            if (j11 < j12) {
                return;
            }
            this.degradedPingsSent = j12 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
            j0 j0Var = j0.f45804a;
            this.writerQueue.i(new i(this.connectionName + " ping", true, this), 0L);
        }
    }

    public final Map<Integer, df0.h> b1() {
        return this.streams;
    }

    public final void b2(int i11) {
        this.lastGoodStreamId = i11;
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final void c2(df0.l lVar) {
        s.i(lVar, "<set-?>");
        this.peerSettings = lVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        p0(df0.a.NO_ERROR, df0.a.CANCEL, null);
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final df0.i getWriter() {
        return this.writer;
    }

    public final void d2(df0.a statusCode) throws IOException {
        s.i(statusCode, "statusCode");
        synchronized (this.writer) {
            l0 l0Var = new l0();
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i11 = this.lastGoodStreamId;
                l0Var.f45121a = i11;
                j0 j0Var = j0.f45804a;
                this.writer.k(i11, statusCode, we0.d.f84108a);
            }
        }
    }

    public final void e2(boolean sendConnectionPreface, ze0.e taskRunner) throws IOException {
        s.i(taskRunner, "taskRunner");
        if (sendConnectionPreface) {
            this.writer.P();
            this.writer.A(this.okHttpSettings);
            if (this.okHttpSettings.c() != 65535) {
                this.writer.l(0, r5 - 65535);
            }
        }
        taskRunner.i().i(new ze0.c(this.connectionName, true, this.readerRunnable), 0L);
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final synchronized void g2(long read) {
        long j11 = this.readBytesTotal + read;
        this.readBytesTotal = j11;
        long j12 = j11 - this.readBytesAcknowledged;
        if (j12 >= this.okHttpSettings.c() / 2) {
            m2(0, j12);
            this.readBytesAcknowledged += j12;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.writer.J0());
        r6 = r2;
        r8.writeBytesTotal += r6;
        r4 = l30.j0.f45804a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r9, boolean r10, jf0.e r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            df0.i r12 = r8.writer
            r12.Z(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L71
            monitor-enter(r8)
        L12:
            long r4 = r8.writeBytesTotal     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            long r6 = r8.writeBytesMaximum     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L39
            java.util.Map<java.lang.Integer, df0.h> r2 = r8.streams     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            if (r2 == 0) goto L31
            java.lang.String r2 = "null cannot be cast to non-null type java.lang.Object"
            kotlin.jvm.internal.s.g(r8, r2)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            r8.wait()     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            goto L12
        L2f:
            r9 = move-exception
            goto L6f
        L31:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
            throw r9     // Catch: java.lang.Throwable -> L2f java.lang.InterruptedException -> L62
        L39:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2f
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2f
            df0.i r4 = r8.writer     // Catch: java.lang.Throwable -> L2f
            int r4 = r4.getMaxFrameSize()     // Catch: java.lang.Throwable -> L2f
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2f
            long r4 = r8.writeBytesTotal     // Catch: java.lang.Throwable -> L2f
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2f
            long r4 = r4 + r6
            r8.writeBytesTotal = r4     // Catch: java.lang.Throwable -> L2f
            l30.j0 r4 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r8)
            long r12 = r12 - r6
            df0.i r4 = r8.writer
            if (r10 == 0) goto L5d
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L5d
            r5 = 1
            goto L5e
        L5d:
            r5 = r3
        L5e:
            r4.Z(r5, r9, r11, r2)
            goto Ld
        L62:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2f
            r9.interrupt()     // Catch: java.lang.Throwable -> L2f
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2f
            r9.<init>()     // Catch: java.lang.Throwable -> L2f
            throw r9     // Catch: java.lang.Throwable -> L2f
        L6f:
            monitor-exit(r8)
            throw r9
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: df0.e.h2(int, boolean, jf0.e, long):void");
    }

    public final void i2(int streamId, boolean outFinished, List<b> alternating) throws IOException {
        s.i(alternating, "alternating");
        this.writer.s(outFinished, streamId, alternating);
    }

    public final void j2(boolean reply, int payload1, int payload2) {
        try {
            this.writer.m(reply, payload1, payload2);
        } catch (IOException e11) {
            r0(e11);
        }
    }

    public final void k2(int streamId, df0.a statusCode) throws IOException {
        s.i(statusCode, "statusCode");
        this.writer.z(streamId, statusCode);
    }

    public final void l2(int streamId, df0.a errorCode) {
        s.i(errorCode, "errorCode");
        this.writerQueue.i(new k(this.connectionName + '[' + streamId + "] writeSynReset", true, this, streamId, errorCode), 0L);
    }

    public final void m2(int streamId, long unacknowledgedBytesRead) {
        this.writerQueue.i(new l(this.connectionName + '[' + streamId + "] windowUpdate", true, this, streamId, unacknowledgedBytesRead), 0L);
    }

    public final void p0(df0.a connectionCode, df0.a streamCode, IOException cause) {
        int i11;
        Object[] array;
        s.i(connectionCode, "connectionCode");
        s.i(streamCode, "streamCode");
        if (we0.d.f84115h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            d2(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.streams.isEmpty()) {
                    array = null;
                } else {
                    array = this.streams.values().toArray(new df0.h[0]);
                    this.streams.clear();
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        df0.h[] hVarArr = (df0.h[]) array;
        if (hVarArr != null) {
            for (df0.h hVar : hVarArr) {
                try {
                    hVar.d(streamCode, cause);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.close();
        } catch (IOException unused4) {
        }
        this.writerQueue.n();
        this.pushQueue.n();
        this.settingsListenerQueue.n();
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final boolean getClient() {
        return this.client;
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Ldf0/e$d;", "Ldf0/g$c;", "Lkotlin/Function0;", "Ll30/j0;", "Ldf0/g;", "reader", "<init>", "(Ldf0/e;Ldf0/g;)V", "b", "()V", "", "inFinished", "", "streamId", "Ljf0/g;", "source", "length", "r", "(ZILjf0/g;I)V", "associatedStreamId", "", "Ldf0/b;", "headerBlock", "q", "(ZIILjava/util/List;)V", "Ldf0/a;", "errorCode", "u", "(ILdf0/a;)V", "clearPrevious", "Ldf0/l;", "settings", "t", "(ZLdf0/l;)V", "a", "o", "ack", "payload1", "payload2", "m", "(ZII)V", "lastGoodStreamId", "Ljf0/h;", "debugData", "s", "(ILdf0/a;Ljf0/h;)V", "", "windowSizeIncrement", "l", "(IJ)V", "streamDependency", "weight", "exclusive", "p", "(IIIZ)V", "promisedStreamId", "requestHeaders", "n", "(IILjava/util/List;)V", "Ldf0/g;", "getReader$okhttp", "()Ldf0/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class d implements g.c, z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final df0.g reader;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f24153b;

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends ze0.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f24154e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ n0 f24155f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z11, e eVar, n0 n0Var) {
                super(str, z11);
                this.f24154e = eVar;
                this.f24155f = n0Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // ze0.a
            public long f() {
                this.f24154e.getListener().b(this.f24154e, (df0.l) this.f24155f.f45123a);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b extends ze0.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f24156e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ df0.h f24157f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z11, e eVar, df0.h hVar) {
                super(str, z11);
                this.f24156e = eVar;
                this.f24157f = hVar;
            }

            @Override // ze0.a
            public long f() {
                try {
                    this.f24156e.getListener().c(this.f24157f);
                    return -1L;
                } catch (IOException e11) {
                    ef0.h.INSTANCE.g().j("Http2Connection.Listener failure for " + this.f24156e.getConnectionName(), 4, e11);
                    try {
                        this.f24157f.d(df0.a.PROTOCOL_ERROR, e11);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class c extends ze0.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f24158e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f24159f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f24160g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z11, e eVar, int i11, int i12) {
                super(str, z11);
                this.f24158e = eVar;
                this.f24159f = i11;
                this.f24160g = i12;
            }

            @Override // ze0.a
            public long f() {
                this.f24158e.j2(true, this.f24159f, this.f24160g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: df0.e$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ze0/c", "Lze0/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0335d extends ze0.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f24161e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f24162f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ df0.l f24163g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0335d(String str, boolean z11, d dVar, boolean z12, df0.l lVar) {
                super(str, z11);
                this.f24161e = dVar;
                this.f24162f = z12;
                this.f24163g = lVar;
            }

            @Override // ze0.a
            public long f() {
                this.f24161e.a(this.f24162f, this.f24163g);
                return -1L;
            }
        }

        public d(e eVar, df0.g reader) {
            s.i(reader, "reader");
            this.f24153b = eVar;
            this.reader = reader;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, df0.l] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void a(boolean clearPrevious, df0.l settings) {
            ?? r13;
            long jC;
            int i11;
            df0.h[] hVarArr;
            s.i(settings, "settings");
            n0 n0Var = new n0();
            df0.i writer = this.f24153b.getWriter();
            e eVar = this.f24153b;
            synchronized (writer) {
                synchronized (eVar) {
                    try {
                        df0.l peerSettings = eVar.getPeerSettings();
                        if (clearPrevious) {
                            r13 = settings;
                        } else {
                            df0.l lVar = new df0.l();
                            lVar.g(peerSettings);
                            lVar.g(settings);
                            r13 = lVar;
                        }
                        n0Var.f45123a = r13;
                        jC = ((long) r13.c()) - ((long) peerSettings.c());
                        hVarArr = (jC == 0 || eVar.b1().isEmpty()) ? null : (df0.h[]) eVar.b1().values().toArray(new df0.h[0]);
                        eVar.c2((df0.l) n0Var.f45123a);
                        eVar.settingsListenerQueue.i(new a(eVar.getConnectionName() + " onSettings", true, eVar, n0Var), 0L);
                        j0 j0Var = j0.f45804a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    eVar.getWriter().e((df0.l) n0Var.f45123a);
                } catch (IOException e11) {
                    eVar.r0(e11);
                }
                j0 j0Var2 = j0.f45804a;
            }
            if (hVarArr != null) {
                for (df0.h hVar : hVarArr) {
                    synchronized (hVar) {
                        hVar.a(jC);
                        j0 j0Var3 = j0.f45804a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [df0.a] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [df0.g, java.io.Closeable] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void b() throws Throwable {
            df0.a aVar;
            df0.a aVar2 = df0.a.INTERNAL_ERROR;
            IOException e11 = null;
            try {
                try {
                    this.reader.g(this);
                    while (this.reader.f(false, this)) {
                    }
                    df0.a aVar3 = df0.a.NO_ERROR;
                    try {
                        this.f24153b.p0(aVar3, df0.a.CANCEL, null);
                        aVar = aVar3;
                    } catch (IOException e12) {
                        e11 = e12;
                        df0.a aVar4 = df0.a.PROTOCOL_ERROR;
                        e eVar = this.f24153b;
                        eVar.p0(aVar4, aVar4, e11);
                        aVar = eVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f24153b.p0(aVar, aVar2, e11);
                    we0.d.m(this.reader);
                    throw th;
                }
            } catch (IOException e13) {
                e11 = e13;
            } catch (Throwable th3) {
                th = th3;
                aVar = aVar2;
                this.f24153b.p0(aVar, aVar2, e11);
                we0.d.m(this.reader);
                throw th;
            }
            aVar2 = this.reader;
            we0.d.m(aVar2);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() throws Throwable {
            b();
            return j0.f45804a;
        }

        @Override // df0.g.c
        public void l(int streamId, long windowSizeIncrement) {
            if (streamId == 0) {
                e eVar = this.f24153b;
                synchronized (eVar) {
                    eVar.writeBytesMaximum = eVar.getWriteBytesMaximum() + windowSizeIncrement;
                    s.g(eVar, "null cannot be cast to non-null type java.lang.Object");
                    eVar.notifyAll();
                    j0 j0Var = j0.f45804a;
                }
                return;
            }
            df0.h hVarX0 = this.f24153b.X0(streamId);
            if (hVarX0 != null) {
                synchronized (hVarX0) {
                    hVarX0.a(windowSizeIncrement);
                    j0 j0Var2 = j0.f45804a;
                }
            }
        }

        @Override // df0.g.c
        public void m(boolean ack, int payload1, int payload2) {
            if (!ack) {
                this.f24153b.writerQueue.i(new c(this.f24153b.getConnectionName() + " ping", true, this.f24153b, payload1, payload2), 0L);
                return;
            }
            e eVar = this.f24153b;
            synchronized (eVar) {
                try {
                    if (payload1 == 1) {
                        eVar.intervalPongsReceived++;
                    } else if (payload1 != 2) {
                        if (payload1 == 3) {
                            eVar.awaitPongsReceived++;
                            s.g(eVar, "null cannot be cast to non-null type java.lang.Object");
                            eVar.notifyAll();
                        }
                        j0 j0Var = j0.f45804a;
                    } else {
                        eVar.degradedPongsReceived++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // df0.g.c
        public void n(int streamId, int promisedStreamId, List<df0.b> requestHeaders) throws Throwable {
            s.i(requestHeaders, "requestHeaders");
            this.f24153b.W1(promisedStreamId, requestHeaders);
        }

        @Override // df0.g.c
        public void q(boolean inFinished, int streamId, int associatedStreamId, List<df0.b> headerBlock) {
            s.i(headerBlock, "headerBlock");
            if (this.f24153b.Y1(streamId)) {
                this.f24153b.V1(streamId, headerBlock, inFinished);
                return;
            }
            e eVar = this.f24153b;
            synchronized (eVar) {
                df0.h hVarX0 = eVar.X0(streamId);
                if (hVarX0 != null) {
                    j0 j0Var = j0.f45804a;
                    hVarX0.x(we0.d.P(headerBlock), inFinished);
                    return;
                }
                if (eVar.isShutdown) {
                    return;
                }
                if (streamId <= eVar.getLastGoodStreamId()) {
                    return;
                }
                if (streamId % 2 == eVar.getNextStreamId() % 2) {
                    return;
                }
                df0.h hVar = new df0.h(streamId, eVar, false, inFinished, we0.d.P(headerBlock));
                eVar.b2(streamId);
                eVar.b1().put(Integer.valueOf(streamId), hVar);
                eVar.taskRunner.i().i(new b(eVar.getConnectionName() + '[' + streamId + "] onStream", true, eVar, hVar), 0L);
            }
        }

        @Override // df0.g.c
        public void r(boolean inFinished, int streamId, jf0.g source, int length) throws IOException {
            s.i(source, "source");
            if (this.f24153b.Y1(streamId)) {
                this.f24153b.U1(streamId, source, length, inFinished);
                return;
            }
            df0.h hVarX0 = this.f24153b.X0(streamId);
            if (hVarX0 == null) {
                this.f24153b.l2(streamId, df0.a.PROTOCOL_ERROR);
                long j11 = length;
                this.f24153b.g2(j11);
                source.skip(j11);
                return;
            }
            hVarX0.w(source, length);
            if (inFinished) {
                hVarX0.x(we0.d.f84109b, true);
            }
        }

        @Override // df0.g.c
        public void s(int lastGoodStreamId, df0.a errorCode, jf0.h debugData) {
            int i11;
            Object[] array;
            s.i(errorCode, "errorCode");
            s.i(debugData, "debugData");
            debugData.F();
            e eVar = this.f24153b;
            synchronized (eVar) {
                array = eVar.b1().values().toArray(new df0.h[0]);
                eVar.isShutdown = true;
                j0 j0Var = j0.f45804a;
            }
            for (df0.h hVar : (df0.h[]) array) {
                if (hVar.getId() > lastGoodStreamId && hVar.t()) {
                    hVar.y(df0.a.REFUSED_STREAM);
                    this.f24153b.Z1(hVar.getId());
                }
            }
        }

        @Override // df0.g.c
        public void t(boolean clearPrevious, df0.l settings) {
            s.i(settings, "settings");
            this.f24153b.writerQueue.i(new C0335d(this.f24153b.getConnectionName() + " applyAndAckSettings", true, this, clearPrevious, settings), 0L);
        }

        @Override // df0.g.c
        public void u(int streamId, df0.a errorCode) {
            s.i(errorCode, "errorCode");
            if (this.f24153b.Y1(streamId)) {
                this.f24153b.X1(streamId, errorCode);
                return;
            }
            df0.h hVarZ1 = this.f24153b.Z1(streamId);
            if (hVarZ1 != null) {
                hVarZ1.y(errorCode);
            }
        }

        @Override // df0.g.c
        public void o() {
        }

        @Override // df0.g.c
        public void p(int streamId, int streamDependency, int weight, boolean exclusive) {
        }
    }
}
