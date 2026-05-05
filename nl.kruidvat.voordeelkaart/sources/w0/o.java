package w0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f82154a;

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<i> f82157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f82158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f82159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f82160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private h f82161e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CaptureRequest f82162f = null;

        b(int i11, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f82160d = i11;
            this.f82157a = Collections.unmodifiableList(new ArrayList(list));
            this.f82158b = stateCallback;
            this.f82159c = executor;
        }

        @Override // w0.o.c
        public h a() {
            return this.f82161e;
        }

        @Override // w0.o.c
        public List<i> b() {
            return this.f82157a;
        }

        @Override // w0.o.c
        public Executor c() {
            return this.f82159c;
        }

        @Override // w0.o.c
        public CameraCaptureSession.StateCallback d() {
            return this.f82158b;
        }

        @Override // w0.o.c
        public Object e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f82161e, bVar.f82161e) && this.f82160d == bVar.f82160d && this.f82157a.size() == bVar.f82157a.size()) {
                    for (int i11 = 0; i11 < this.f82157a.size(); i11++) {
                        if (!this.f82157a.get(i11).equals(bVar.f82157a.get(i11))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // w0.o.c
        public int f() {
            return this.f82160d;
        }

        @Override // w0.o.c
        public void g(h hVar) {
            if (this.f82160d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f82161e = hVar;
        }

        @Override // w0.o.c
        public void h(CaptureRequest captureRequest) {
            this.f82162f = captureRequest;
        }

        public int hashCode() {
            int iHashCode = this.f82157a.hashCode() ^ 31;
            int i11 = (iHashCode << 5) - iHashCode;
            h hVar = this.f82161e;
            int iHashCode2 = (hVar == null ? 0 : hVar.hashCode()) ^ i11;
            return this.f82160d ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private interface c {
        h a();

        List<i> b();

        Executor c();

        CameraCaptureSession.StateCallback d();

        Object e();

        int f();

        void g(h hVar);

        void h(CaptureRequest captureRequest);
    }

    public o(int i11, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f82154a = new b(i11, list, executor, stateCallback);
        } else {
            this.f82154a = new a(i11, list, executor, stateCallback);
        }
    }

    public static List<OutputConfiguration> h(List<i> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<i> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().i());
        }
        return arrayList;
    }

    static List<i> i(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i.j(it.next()));
        }
        return arrayList;
    }

    public Executor a() {
        return this.f82154a.c();
    }

    public h b() {
        return this.f82154a.a();
    }

    public List<i> c() {
        return this.f82154a.b();
    }

    public int d() {
        return this.f82154a.f();
    }

    public CameraCaptureSession.StateCallback e() {
        return this.f82154a.d();
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f82154a.equals(((o) obj).f82154a);
        }
        return false;
    }

    public void f(h hVar) {
        this.f82154a.g(hVar);
    }

    public void g(CaptureRequest captureRequest) {
        this.f82154a.h(captureRequest);
    }

    public int hashCode() {
        return this.f82154a.hashCode();
    }

    public Object j() {
        return this.f82154a.e();
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f82155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f82156b;

        a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f82155a = sessionConfiguration;
            this.f82156b = Collections.unmodifiableList(o.i(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // w0.o.c
        public h a() {
            return h.b(this.f82155a.getInputConfiguration());
        }

        @Override // w0.o.c
        public List<i> b() {
            return this.f82156b;
        }

        @Override // w0.o.c
        public Executor c() {
            return this.f82155a.getExecutor();
        }

        @Override // w0.o.c
        public CameraCaptureSession.StateCallback d() {
            return this.f82155a.getStateCallback();
        }

        @Override // w0.o.c
        public Object e() {
            return this.f82155a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f82155a, ((a) obj).f82155a);
            }
            return false;
        }

        @Override // w0.o.c
        public int f() {
            return this.f82155a.getSessionType();
        }

        @Override // w0.o.c
        public void g(h hVar) {
            this.f82155a.setInputConfiguration((InputConfiguration) hVar.a());
        }

        @Override // w0.o.c
        public void h(CaptureRequest captureRequest) {
            this.f82155a.setSessionParameters(captureRequest);
        }

        public int hashCode() {
            return this.f82155a.hashCode();
        }

        a(int i11, List<i> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i11, o.h(list), executor, stateCallback));
        }
    }
}
