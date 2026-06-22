import React, { useState } from 'react';
import { Table, Tag, Input, Select, Button, Space } from 'antd';
import { SearchOutlined, ImportOutlined } from '@ant-design/icons';
import type { ColumnsType } from 'antd/es/table';

interface ContainerRecord {
  id: number;
  containerNo: string;
  customerCode: string;
  currentStatus: string;
  vesselName: string;
  eta: string;
  deliveryDate: string;
}

const STATUS_COLOURS: Record<string, string> = {
  NEWLY_REGISTERED: 'blue',
  ON_WATER: 'cyan',
  AT_WHARF: 'geekblue',
  DELIVERY_SCHEDULED: 'orange',
  DELIVERY_CONFIRMED: 'gold',
  AT_SITE: 'purple',
  READY_FOR_COLLECTION: 'lime',
  EMPTY_COLLECTED: 'green',
  DEHIRED: 'default',
};

const columns: ColumnsType<ContainerRecord> = [
  { title: 'Container No', dataIndex: 'containerNo', key: 'containerNo' },
  { title: 'Customer Code', dataIndex: 'customerCode', key: 'customerCode' },
  {
    title: 'Status',
    dataIndex: 'currentStatus',
    key: 'currentStatus',
    render: (status: string) => (
      <Tag color={STATUS_COLOURS[status] || 'default'}>
        {status?.replace(/_/g, ' ')}
      </Tag>
    ),
  },
  { title: 'Vessel', dataIndex: 'vesselName', key: 'vesselName' },
  { title: 'ETA', dataIndex: 'eta', key: 'eta' },
  { title: 'Delivery Date', dataIndex: 'deliveryDate', key: 'deliveryDate' },
];

const ContainerList: React.FC = () => {
  const [data] = useState<ContainerRecord[]>([]);
  const [loading] = useState(false);

  return (
    <div>
      <h2>Containers</h2>
      <Space style={{ marginBottom: 16 }} wrap>
        <Input placeholder="Search container no." prefix={<SearchOutlined />} style={{ width: 220 }} />
        <Select
          placeholder="Filter by status"
          style={{ width: 200 }}
          allowClear
          options={Object.keys(STATUS_COLOURS).map((s) => ({ label: s.replace(/_/g, ' '), value: s }))}
        />
        <Button type="primary" icon={<ImportOutlined />}>
          Import Report
        </Button>
      </Space>
      <Table columns={columns} dataSource={data} loading={loading} rowKey="id" pagination={{ pageSize: 10 }} />
    </div>
  );
};

export default ContainerList;
