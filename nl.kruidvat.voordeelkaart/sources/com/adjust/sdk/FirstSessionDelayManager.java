package com.adjust.sdk;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class FirstSessionDelayManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityHandler f13254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13255b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13256c = 0;

    public FirstSessionDelayManager(ActivityHandler activityHandler) {
        this.f13254a = activityHandler;
    }

    public final void a(Runnable runnable, String str) {
        if (this.f13256c != 3) {
            runnable.run();
            return;
        }
        this.f13254a.getAdjustConfig().getLogger().debug("Enqueuing \"" + str + "\" action to be executed after first session delay ends", new Object[0]);
        this.f13255b.add(runnable);
    }

    public final void a(String str, IRunActivityHandler iRunActivityHandler) {
        if (this.f13256c == 3) {
            this.f13254a.getAdjustConfig().getLogger().debug("Enqueuing \"" + str + "\" action to be executed after first session delay ends", new Object[0]);
            this.f13254a.getAdjustConfig().preLaunchActions.preLaunchActionsArray.add(iRunActivityHandler);
            return;
        }
        iRunActivityHandler.run(this.f13254a);
    }
}
