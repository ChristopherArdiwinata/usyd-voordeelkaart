package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends androidx.core.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RecyclerView f8418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f8419b;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s f8420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<View, androidx.core.view.a> f8421b = new WeakHashMap();

        public a(@NonNull s sVar) {
            this.f8420a = sVar;
        }

        androidx.core.view.a a(View view) {
            return this.f8421b.remove(view);
        }

        void b(View view) {
            androidx.core.view.a aVarL = ViewCompat.l(view);
            if (aVarL == null || aVarL == this) {
                return;
            }
            this.f8421b.put(view, aVarL);
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            return aVar != null ? aVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(@NonNull View view) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            return aVar != null ? aVar.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                aVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f8420a.b() || this.f8420a.f8418a.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                return;
            }
            this.f8420a.f8418a.getLayoutManager().a1(view, accessibilityNodeInfoCompat);
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                aVar.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            }
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                aVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f8421b.get(viewGroup);
            return aVar != null ? aVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(@NonNull View view, int i11, Bundle bundle) {
            if (this.f8420a.b() || this.f8420a.f8418a.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i11, bundle);
            }
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                if (aVar.performAccessibilityAction(view, i11, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i11, bundle)) {
                return true;
            }
            return this.f8420a.f8418a.getLayoutManager().u1(view, i11, bundle);
        }

        @Override // androidx.core.view.a
        public void sendAccessibilityEvent(@NonNull View view, int i11) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                aVar.sendAccessibilityEvent(view, i11);
            } else {
                super.sendAccessibilityEvent(view, i11);
            }
        }

        @Override // androidx.core.view.a
        public void sendAccessibilityEventUnchecked(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f8421b.get(view);
            if (aVar != null) {
                aVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public s(@NonNull RecyclerView recyclerView) {
        this.f8418a = recyclerView;
        androidx.core.view.a aVarA = a();
        if (aVarA == null || !(aVarA instanceof a)) {
            this.f8419b = new a(this);
        } else {
            this.f8419b = (a) aVarA;
        }
    }

    @NonNull
    public androidx.core.view.a a() {
        return this.f8419b;
    }

    boolean b() {
        return this.f8418a.u0();
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || b()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().W0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        if (b() || this.f8418a.getLayoutManager() == null) {
            return;
        }
        this.f8418a.getLayoutManager().Y0(accessibilityNodeInfoCompat);
    }

    @Override // androidx.core.view.a
    public boolean performAccessibilityAction(@NonNull View view, int i11, Bundle bundle) {
        if (super.performAccessibilityAction(view, i11, bundle)) {
            return true;
        }
        if (b() || this.f8418a.getLayoutManager() == null) {
            return false;
        }
        return this.f8418a.getLayoutManager().s1(i11, bundle);
    }
}
