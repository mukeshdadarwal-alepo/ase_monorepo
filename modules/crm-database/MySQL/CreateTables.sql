CREATE TABLE pipelineprocessors (
  PROCESSORINDEX bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'Processor index',
  OPERATIONINDEX bigint(20) DEFAULT NULL COMMENT 'Operation index',
  PROCESSORTYPE varchar(150) DEFAULT NULL COMMENT 'Type of processor',
  PROCESSORDATA varchar(250) DEFAULT NULL COMMENT 'Processor data',
  PROCESSORARGUMENTS text COMMENT 'Arguments of processor',
  PARENTPROCESSORINDEX bigint(20) DEFAULT NULL COMMENT 'Parent processor index',
  RETURNEXECUTION tinyint(4) DEFAULT '0' COMMENT 'Flag to return based on Error Condition',
  PRIMARY KEY (PROCESSORINDEX)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COMMENT='This table maintain Pipeline processor';


CREATE UNIQUE INDEX IDX_OPERATION_NAME 
ON pipelineoperations (OPERATIONNAME);