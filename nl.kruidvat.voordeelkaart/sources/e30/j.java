package e30;

import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: OkHttpFrameLogger.java */
/* JADX INFO: loaded from: classes5.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Logger f24840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Level f24841b;

    /* JADX INFO: compiled from: OkHttpFrameLogger.java */
    enum a {
        INBOUND,
        OUTBOUND
    }

    /* JADX INFO: compiled from: OkHttpFrameLogger.java */
    private enum b {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);

        private final int bit;

        b(int i11) {
            this.bit = i11;
        }

        public int a() {
            return this.bit;
        }
    }

    j(Level level, Class<?> cls) {
        this(level, Logger.getLogger(cls.getName()));
    }

    private boolean a() {
        return this.f24840a.isLoggable(this.f24841b);
    }

    private static String l(f30.i iVar) {
        EnumMap enumMap = new EnumMap(b.class);
        for (b bVar : b.values()) {
            if (iVar.d(bVar.a())) {
                enumMap.put(bVar, Integer.valueOf(iVar.a(bVar.a())));
            }
        }
        return enumMap.toString();
    }

    private static String m(jf0.e eVar) {
        if (eVar.getSize() <= 64) {
            return eVar.S1().n();
        }
        return eVar.T1((int) Math.min(eVar.getSize(), 64L)).n() + "...";
    }

    void b(a aVar, int i11, jf0.e eVar, int i12, boolean z11) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " DATA: streamId=" + i11 + " endStream=" + z11 + " length=" + i12 + " bytes=" + m(eVar));
        }
    }

    void c(a aVar, int i11, f30.a aVar2, jf0.h hVar) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " GO_AWAY: lastStreamId=" + i11 + " errorCode=" + aVar2 + " length=" + hVar.F() + " bytes=" + m(new jf0.e().q0(hVar)));
        }
    }

    void d(a aVar, int i11, List<f30.d> list, boolean z11) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " HEADERS: streamId=" + i11 + " headers=" + list + " endStream=" + z11);
        }
    }

    void e(a aVar, long j11) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " PING: ack=false bytes=" + j11);
        }
    }

    void f(a aVar, long j11) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " PING: ack=true bytes=" + j11);
        }
    }

    void g(a aVar, int i11, int i12, List<f30.d> list) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " PUSH_PROMISE: streamId=" + i11 + " promisedStreamId=" + i12 + " headers=" + list);
        }
    }

    void h(a aVar, int i11, f30.a aVar2) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " RST_STREAM: streamId=" + i11 + " errorCode=" + aVar2);
        }
    }

    void i(a aVar, f30.i iVar) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " SETTINGS: ack=false settings=" + l(iVar));
        }
    }

    void j(a aVar) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " SETTINGS: ack=true");
        }
    }

    void k(a aVar, int i11, long j11) {
        if (a()) {
            this.f24840a.log(this.f24841b, aVar + " WINDOW_UPDATE: streamId=" + i11 + " windowSizeIncrement=" + j11);
        }
    }

    j(Level level, Logger logger) {
        this.f24841b = (Level) ct.o.o(level, "level");
        this.f24840a = (Logger) ct.o.o(logger, "logger");
    }
}
