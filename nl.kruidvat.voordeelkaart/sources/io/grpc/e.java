package io.grpc;

import io.grpc.a;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: EquivalentAddressGroup.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a.c<String> f38661d = a.c.a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<SocketAddress> f38662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f38663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38664c;

    public e(List<SocketAddress> list, a aVar) {
        ct.o.e(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f38662a = listUnmodifiableList;
        this.f38663b = (a) ct.o.o(aVar, "attrs");
        this.f38664c = listUnmodifiableList.hashCode();
    }

    public List<SocketAddress> a() {
        return this.f38662a;
    }

    public a b() {
        return this.f38663b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f38662a.size() != eVar.f38662a.size()) {
            return false;
        }
        for (int i11 = 0; i11 < this.f38662a.size(); i11++) {
            if (!this.f38662a.get(i11).equals(eVar.f38662a.get(i11))) {
                return false;
            }
        }
        return this.f38663b.equals(eVar.f38663b);
    }

    public int hashCode() {
        return this.f38664c;
    }

    public String toString() {
        return "[" + this.f38662a + "/" + this.f38663b + "]";
    }

    public e(SocketAddress socketAddress) {
        this(socketAddress, a.f38626c);
    }

    public e(SocketAddress socketAddress, a aVar) {
        this((List<SocketAddress>) Collections.singletonList(socketAddress), aVar);
    }
}
