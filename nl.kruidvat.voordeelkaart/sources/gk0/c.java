package gk0;

import gk0.e;
import gk0.h;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BuiltInFactories.java */
/* JADX INFO: loaded from: classes6.dex */
class c {

    /* JADX INFO: compiled from: BuiltInFactories.java */
    static final class a extends c {
        a() {
        }

        @Override // gk0.c
        List<? extends e.a> a(Executor executor) {
            return Arrays.asList(new g(), new i(executor));
        }

        @Override // gk0.c
        List<? extends h.a> b() {
            return Collections.singletonList(new s());
        }
    }

    c() {
    }

    List<? extends e.a> a(Executor executor) {
        return Collections.singletonList(new i(executor));
    }

    List<? extends h.a> b() {
        return Collections.EMPTY_LIST;
    }
}
