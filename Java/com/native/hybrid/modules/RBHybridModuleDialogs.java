package com.native.hybrid.modules;

import com.native.hybrid.RBHybridCommand;
import com.native.hybrid.RBHybridModule;

/* JADX INFO: loaded from: classes.dex */
public class RBHybridModuleDialogs extends RBHybridModule {
    private static final String MODULE_ID = "Dialogs";

    public RBHybridModuleDialogs() {
        super(MODULE_ID);
    }

    @Override // com.native.hybrid.RBHybridModule
    public void execute(RBHybridCommand command) {
        command.executeCallback(false, null);
    }
}
