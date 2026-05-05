package com.google.firebase.firestore.remote;

import java.util.List;

/* JADX INFO: compiled from: WatchChange.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 {

    /* JADX INFO: compiled from: WatchChange.java */
    public static final class b extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Integer> f19462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Integer> f19463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final pv.k f19464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final pv.r f19465d;

        public b(List<Integer> list, List<Integer> list2, pv.k kVar, pv.r rVar) {
            super();
            this.f19462a = list;
            this.f19463b = list2;
            this.f19464c = kVar;
            this.f19465d = rVar;
        }

        public pv.k a() {
            return this.f19464c;
        }

        public pv.r b() {
            return this.f19465d;
        }

        public List<Integer> c() {
            return this.f19463b;
        }

        public List<Integer> d() {
            return this.f19462a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (!this.f19462a.equals(bVar.f19462a) || !this.f19463b.equals(bVar.f19463b) || !this.f19464c.equals(bVar.f19464c)) {
                    return false;
                }
                pv.r rVar = this.f19465d;
                pv.r rVar2 = bVar.f19465d;
                if (rVar != null) {
                    return rVar.equals(rVar2);
                }
                if (rVar2 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = ((((this.f19462a.hashCode() * 31) + this.f19463b.hashCode()) * 31) + this.f19464c.hashCode()) * 31;
            pv.r rVar = this.f19465d;
            return iHashCode + (rVar != null ? rVar.hashCode() : 0);
        }

        public String toString() {
            return "DocumentChange{updatedTargetIds=" + this.f19462a + ", removedTargetIds=" + this.f19463b + ", key=" + this.f19464c + ", newDocument=" + this.f19465d + '}';
        }
    }

    /* JADX INFO: compiled from: WatchChange.java */
    public static final class c extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final uv.a f19467b;

        public c(int i11, uv.a aVar) {
            super();
            this.f19466a = i11;
            this.f19467b = aVar;
        }

        public uv.a a() {
            return this.f19467b;
        }

        public int b() {
            return this.f19466a;
        }

        public String toString() {
            return "ExistenceFilterWatchChange{targetId=" + this.f19466a + ", existenceFilter=" + this.f19467b + '}';
        }
    }

    /* JADX INFO: compiled from: WatchChange.java */
    public static final class d extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f19468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Integer> f19469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.protobuf.i f19470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.grpc.x f19471d;

        public d(e eVar, List<Integer> list, com.google.protobuf.i iVar, io.grpc.x xVar) {
            super();
            vv.b.c(xVar == null || eVar == e.Removed, "Got cause for a target change that was not a removal", new Object[0]);
            this.f19468a = eVar;
            this.f19469b = list;
            this.f19470c = iVar;
            if (xVar == null || xVar.o()) {
                this.f19471d = null;
            } else {
                this.f19471d = xVar;
            }
        }

        public io.grpc.x a() {
            return this.f19471d;
        }

        public e b() {
            return this.f19468a;
        }

        public com.google.protobuf.i c() {
            return this.f19470c;
        }

        public List<Integer> d() {
            return this.f19469b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f19468a != dVar.f19468a || !this.f19469b.equals(dVar.f19469b) || !this.f19470c.equals(dVar.f19470c)) {
                    return false;
                }
                io.grpc.x xVar = this.f19471d;
                if (xVar != null) {
                    return dVar.f19471d != null && xVar.m().equals(dVar.f19471d.m());
                }
                if (dVar.f19471d == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = ((((this.f19468a.hashCode() * 31) + this.f19469b.hashCode()) * 31) + this.f19470c.hashCode()) * 31;
            io.grpc.x xVar = this.f19471d;
            return iHashCode + (xVar != null ? xVar.m().hashCode() : 0);
        }

        public String toString() {
            return "WatchTargetChange{changeType=" + this.f19468a + ", targetIds=" + this.f19469b + '}';
        }
    }

    /* JADX INFO: compiled from: WatchChange.java */
    public enum e {
        NoChange,
        Added,
        Removed,
        Current,
        Reset
    }

    private c0() {
    }
}
