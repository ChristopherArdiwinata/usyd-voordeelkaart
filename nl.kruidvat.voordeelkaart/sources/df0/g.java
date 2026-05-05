package df0;

import com.adyen.threeds2.R;
import df0.c;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jf0.n0;
import jf0.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Http2Reader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 32\u00020\u0001:\u0003'),B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J/\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J/\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J/\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Ldf0/g;", "Ljava/io/Closeable;", "Ljf0/g;", "source", "", "client", "<init>", "(Ljf0/g;Z)V", "Ldf0/g$c;", "handler", "", "length", "flags", "streamId", "Ll30/j0;", "z", "(Ldf0/g$c;III)V", "padding", "", "Ldf0/b;", "u", "(IIII)Ljava/util/List;", "k", "I", "E", "(Ldf0/g$c;I)V", "a0", "b0", m20.a.f49005b, "A", "s", "d0", "g", "(Ldf0/g$c;)V", "requireSettings", "f", "(ZLdf0/g$c;)Z", "close", "()V", "a", "Ljf0/g;", "b", "Z", "Ldf0/g$b;", "c", "Ldf0/g$b;", "continuation", "Ldf0/c$a;", "d", "Ldf0/c$a;", "hpackReader", "e", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f24198f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jf0.g source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b continuation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c.a hpackReader;

    /* JADX INFO: renamed from: df0.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ldf0/g$a;", "", "<init>", "()V", "", "length", "flags", "padding", "b", "(III)I", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return g.f24198f;
        }

        public final int b(int length, int flags, int padding) throws IOException {
            if ((flags & 8) != 0) {
                length--;
            }
            if (padding <= length) {
                return length - padding;
            }
            throw new IOException("PROTOCOL_ERROR padding " + padding + " > remaining length " + length);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Ldf0/g$c;", "", "", "inFinished", "", "streamId", "Ljf0/g;", "source", "length", "Ll30/j0;", "r", "(ZILjf0/g;I)V", "associatedStreamId", "", "Ldf0/b;", "headerBlock", "q", "(ZIILjava/util/List;)V", "Ldf0/a;", "errorCode", "u", "(ILdf0/a;)V", "clearPrevious", "Ldf0/l;", "settings", "t", "(ZLdf0/l;)V", "o", "()V", "ack", "payload1", "payload2", "m", "(ZII)V", "lastGoodStreamId", "Ljf0/h;", "debugData", "s", "(ILdf0/a;Ljf0/h;)V", "", "windowSizeIncrement", "l", "(IJ)V", "streamDependency", "weight", "exclusive", "p", "(IIIZ)V", "promisedStreamId", "requestHeaders", "n", "(IILjava/util/List;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {
        void l(int streamId, long windowSizeIncrement);

        void m(boolean ack, int payload1, int payload2);

        void n(int streamId, int promisedStreamId, List<df0.b> requestHeaders) throws IOException;

        void o();

        void p(int streamId, int streamDependency, int weight, boolean exclusive);

        void q(boolean inFinished, int streamId, int associatedStreamId, List<df0.b> headerBlock);

        void r(boolean inFinished, int streamId, jf0.g source, int length) throws IOException;

        void s(int lastGoodStreamId, a errorCode, jf0.h debugData);

        void t(boolean clearPrevious, l settings);

        void u(int streamId, a errorCode);
    }

    static {
        Logger logger = Logger.getLogger(d.class.getName());
        s.h(logger, "getLogger(Http2::class.java.name)");
        f24198f = logger;
    }

    public g(jf0.g source, boolean z11) {
        s.i(source, "source");
        this.source = source;
        this.client = z11;
        b bVar = new b(source);
        this.continuation = bVar;
        this.hpackReader = new c.a(bVar, 4096, 0, 4, null);
    }

    private final void A(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 8) {
            throw new IOException("TYPE_PING length != 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.m((flags & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void E(c handler, int streamId) throws IOException {
        int i11 = this.source.readInt();
        handler.p(streamId, i11 & Integer.MAX_VALUE, we0.d.d(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    private final void I(c handler, int length, int flags, int streamId) throws IOException {
        if (length == 5) {
            if (streamId == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            E(handler, streamId);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + length + " != 5");
        }
    }

    private final void S(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (flags & 8) != 0 ? we0.d.d(this.source.readByte(), 255) : 0;
        handler.n(streamId, this.source.readInt() & Integer.MAX_VALUE, u(INSTANCE.b(length - 4, flags, iD), iD, flags, streamId));
    }

    private final void a0(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + length + " != 4");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i11 = this.source.readInt();
        a aVarA = a.INSTANCE.a(i11);
        if (aVarA != null) {
            handler.u(streamId, aVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i11);
    }

    private final void b0(c handler, int length, int flags, int streamId) throws IOException {
        int i11;
        if (streamId != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((flags & 1) != 0) {
            if (length != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.o();
            return;
        }
        if (length % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + length);
        }
        l lVar = new l();
        f40.e eVarV = f40.k.v(f40.k.w(0, length), 6);
        int first = eVarV.getFirst();
        int last = eVarV.getLast();
        int step = eVarV.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int iE = we0.d.e(this.source.readShort(), 65535);
                i11 = this.source.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i11 < 16384 || i11 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i11 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i11 != 0 && i11 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                lVar.h(iE, i11);
                if (first == last) {
                    break;
                } else {
                    first += step;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i11);
        }
        handler.t(false, lVar);
    }

    private final void d0(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + length);
        }
        long jF = we0.d.f(this.source.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.l(streamId, jF);
    }

    private final void k(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z11 = (flags & 1) != 0;
        if ((flags & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (flags & 8) != 0 ? we0.d.d(this.source.readByte(), 255) : 0;
        handler.r(z11, streamId, this.source, INSTANCE.b(length, flags, iD));
        this.source.skip(iD);
    }

    private final void s(c handler, int length, int flags, int streamId) throws IOException {
        if (length < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + length);
        }
        if (streamId != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i11 = this.source.readInt();
        int i12 = this.source.readInt();
        int i13 = length - 8;
        a aVarA = a.INSTANCE.a(i12);
        if (aVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i12);
        }
        jf0.h hVarQ0 = jf0.h.f42025e;
        if (i13 > 0) {
            hVarQ0 = this.source.Q0(i13);
        }
        handler.s(i11, aVarA, hVarQ0);
    }

    private final List<df0.b> u(int length, int padding, int flags, int streamId) throws IOException {
        this.continuation.k(length);
        b bVar = this.continuation;
        bVar.s(bVar.getLeft());
        this.continuation.u(padding);
        this.continuation.g(flags);
        this.continuation.z(streamId);
        this.hpackReader.k();
        return this.hpackReader.e();
    }

    private final void z(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z11 = (flags & 1) != 0;
        int iD = (flags & 8) != 0 ? we0.d.d(this.source.readByte(), 255) : 0;
        if ((flags & 32) != 0) {
            E(handler, streamId);
            length -= 5;
        }
        handler.q(z11, streamId, -1, u(INSTANCE.b(length, flags, iD), iD, flags, streamId));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean f(boolean requireSettings, c handler) throws IOException {
        s.i(handler, "handler");
        try {
            this.source.K0(9L);
            int iJ = we0.d.J(this.source);
            if (iJ > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iJ);
            }
            int iD = we0.d.d(this.source.readByte(), 255);
            int iD2 = we0.d.d(this.source.readByte(), 255);
            int i11 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger = f24198f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.f24116a.c(true, i11, iJ, iD, iD2));
            }
            if (requireSettings && iD != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + d.f24116a.b(iD));
            }
            switch (iD) {
                case 0:
                    k(handler, iJ, iD2, i11);
                    return true;
                case 1:
                    z(handler, iJ, iD2, i11);
                    return true;
                case 2:
                    I(handler, iJ, iD2, i11);
                    return true;
                case 3:
                    a0(handler, iJ, iD2, i11);
                    return true;
                case 4:
                    b0(handler, iJ, iD2, i11);
                    return true;
                case 5:
                    S(handler, iJ, iD2, i11);
                    return true;
                case 6:
                    A(handler, iJ, iD2, i11);
                    return true;
                case 7:
                    s(handler, iJ, iD2, i11);
                    return true;
                case 8:
                    d0(handler, iJ, iD2, i11);
                    return true;
                default:
                    this.source.skip(iJ);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void g(c handler) throws IOException {
        s.i(handler, "handler");
        if (this.client) {
            if (!f(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        jf0.g gVar = this.source;
        jf0.h hVar = d.CONNECTION_PREFACE;
        jf0.h hVarQ0 = gVar.Q0(hVar.F());
        Logger logger = f24198f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(we0.d.t("<< CONNECTION " + hVarQ0.n(), new Object[0]));
        }
        if (s.e(hVar, hVarQ0)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + hVarQ0.M());
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\"\u0010$\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\"\u0010'\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b%\u0010\u0019\"\u0004\b&\u0010\u001bR\"\u0010*\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006+"}, d2 = {"Ldf0/g$b;", "Ljf0/n0;", "Ljf0/g;", "source", "<init>", "(Ljf0/g;)V", "Ll30/j0;", "f", "()V", "Ljf0/e;", "sink", "", "byteCount", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Ljf0/e;J)J", "Ljf0/o0;", "o", "()Ljf0/o0;", "close", "a", "Ljf0/g;", "", "b", "I", "getLength", "()I", "s", "(I)V", "length", "c", "getFlags", "g", "flags", "d", "getStreamId", "z", "streamId", "e", "k", "left", "getPadding", "u", "padding", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final jf0.g source;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int length;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int flags;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int streamId;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private int left;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int padding;

        public b(jf0.g source) {
            s.i(source, "source");
            this.source = source;
        }

        private final void f() throws IOException {
            int i11 = this.streamId;
            int iJ = we0.d.J(this.source);
            this.left = iJ;
            this.length = iJ;
            int iD = we0.d.d(this.source.readByte(), 255);
            this.flags = we0.d.d(this.source.readByte(), 255);
            Companion companion = g.INSTANCE;
            if (companion.a().isLoggable(Level.FINE)) {
                companion.a().fine(d.f24116a.c(true, this.streamId, this.length, iD, this.flags));
            }
            int i12 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i12;
            if (iD == 9) {
                if (i12 != i11) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        @Override // jf0.n0
        public long H1(jf0.e sink, long byteCount) throws IOException {
            s.i(sink, "sink");
            while (true) {
                int i11 = this.left;
                if (i11 != 0) {
                    long jH1 = this.source.H1(sink, Math.min(byteCount, i11));
                    if (jH1 == -1) {
                        return -1L;
                    }
                    this.left -= (int) jH1;
                    return jH1;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                f();
            }
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        public final void g(int i11) {
            this.flags = i11;
        }

        public final void k(int i11) {
            this.left = i11;
        }

        @Override // jf0.n0
        /* JADX INFO: renamed from: o */
        public o0 getTimeout() {
            return this.source.getTimeout();
        }

        public final void s(int i11) {
            this.length = i11;
        }

        public final void u(int i11) {
            this.padding = i11;
        }

        public final void z(int i11) {
            this.streamId = i11;
        }

        @Override // jf0.n0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
