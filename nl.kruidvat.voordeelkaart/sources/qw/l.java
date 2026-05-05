package qw;

import com.google.protobuf.b0;

/* JADX INFO: compiled from: SessionVerbosity.java */
/* JADX INFO: loaded from: classes4.dex */
public enum l implements b0.c {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final b0.d<l> internalValueMap = new b0.d<l>() { // from class: qw.l.a
        @Override // com.google.protobuf.b0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l findValueByNumber(int i11) {
            return l.b(i11);
        }
    };
    private final int value;

    /* JADX INFO: compiled from: SessionVerbosity.java */
    private static final class b implements b0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b0.e f63830a = new b();

        private b() {
        }

        @Override // com.google.protobuf.b0.e
        public boolean isInRange(int i11) {
            return l.b(i11) != null;
        }
    }

    l(int i11) {
        this.value = i11;
    }

    public static l b(int i11) {
        if (i11 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i11 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static b0.e c() {
        return b.f63830a;
    }

    @Override // com.google.protobuf.b0.c
    public final int getNumber() {
        return this.value;
    }
}
