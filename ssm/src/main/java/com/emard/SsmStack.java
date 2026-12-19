package com.emard;

import software.amazon.awscdk.services.ssm.StringParameter;
import software.constructs.Construct;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;

public class SsmStack extends Stack {
    public SsmStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public SsmStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        StringParameter ssmParameter = StringParameter.Builder.create(this, "mySsmParameter")
                .parameterName("/vpc/demoVPCID")
                .stringValue("vpc-07573ed34a1497ba8")
                .build();

    }
}
