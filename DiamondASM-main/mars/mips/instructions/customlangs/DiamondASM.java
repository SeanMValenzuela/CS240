package mars.mips.instructions.customlangs;

import mars.simulator.*;
import mars.mips.hardware.*;
import mars.*;
import mars.util.*;
import mars.mips.instructions.*;

public class DiamondASM extends CustomAssembly {

    @Override
    public String getName() {
        return "DiamondASM";
    }

    @Override
    public String getDescription() {
        return "A custom baseball analytics assembly language.";
    }

    @Override
    protected void populate() {

    }
}