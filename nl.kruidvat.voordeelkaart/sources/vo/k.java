package vo;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import uo.w;

/* JADX INFO: compiled from: JDKValueInstantiators.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: compiled from: JDKValueInstantiators.java */
    private static class a extends w.a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f81443b = new a();

        public a() {
            super((Class<?>) ArrayList.class);
        }

        @Override // uo.w
        public boolean j() {
            return true;
        }

        @Override // uo.w
        public boolean l() {
            return true;
        }

        @Override // uo.w
        public Object y(ro.g gVar) throws IOException {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: JDKValueInstantiators.java */
    private static class b extends w.a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Object f81444b;

        public b(Object obj) {
            super(obj.getClass());
            this.f81444b = obj;
        }

        @Override // uo.w
        public boolean j() {
            return true;
        }

        @Override // uo.w
        public boolean l() {
            return true;
        }

        @Override // uo.w
        public Object y(ro.g gVar) throws IOException {
            return this.f81444b;
        }
    }

    /* JADX INFO: compiled from: JDKValueInstantiators.java */
    private static class c extends w.a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f81445b = new c();

        public c() {
            super((Class<?>) HashMap.class);
        }

        @Override // uo.w
        public boolean j() {
            return true;
        }

        @Override // uo.w
        public boolean l() {
            return true;
        }

        @Override // uo.w
        public Object y(ro.g gVar) throws IOException {
            return new HashMap();
        }
    }

    /* JADX INFO: compiled from: JDKValueInstantiators.java */
    private static class d extends w.a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f81446b = new d();

        public d() {
            super((Class<?>) LinkedHashMap.class);
        }

        @Override // uo.w
        public boolean j() {
            return true;
        }

        @Override // uo.w
        public boolean l() {
            return true;
        }

        @Override // uo.w
        public Object y(ro.g gVar) throws IOException {
            return new LinkedHashMap();
        }
    }

    public static uo.w a(ro.f fVar, Class<?> cls) {
        if (cls == com.fasterxml.jackson.core.f.class) {
            return new wo.r();
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls == ArrayList.class) {
                return a.f81443b;
            }
            Set set = Collections.EMPTY_SET;
            if (set.getClass() == cls) {
                return new b(set);
            }
            List list = Collections.EMPTY_LIST;
            if (list.getClass() == cls) {
                return new b(list);
            }
            return null;
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (cls == LinkedHashMap.class) {
            return d.f81446b;
        }
        if (cls == HashMap.class) {
            return c.f81445b;
        }
        Map map = Collections.EMPTY_MAP;
        if (map.getClass() == cls) {
            return new b(map);
        }
        return null;
    }
}
